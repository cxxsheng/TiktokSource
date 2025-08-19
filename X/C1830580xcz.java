package X;

import Y.ACallableS423S0100000_36;
import android.os.Message;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.ss.android.ugc.aweme.lab.model.DouLabType;
import com.ss.android.ugc.aweme.lab.model.data.Idea;
import com.ss.android.ugc.aweme.lab.model.data.IdeaList;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0xcz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1830580xcz extends C0G80<C1828960xaN> {
    public boolean a = true;
    public final C1828960xaN b = new C1828960xaN();
    public List<Idea> c = CollectionsKt__CollectionsKt.emptyList();
    public List<Idea> d = CollectionsKt__CollectionsKt.emptyList();

    @Override // X.C0G80
    public final boolean checkParams(Object... params) {
        Intrinsics.checkNotNullParameter(params, "params");
        return true;
    }

    @Override // X.C0G80
    public final boolean sendRequest(Object... params) {
        Intrinsics.checkNotNullParameter(params, "params");
        if (!super.sendRequest(params)) {
            return false;
        }
        if (C1830590xd0.LIZLLL.LJFF()) {
            this.a = false;
            DouLabType douLabType = DouLabType.INNER;
            C1008460cEz.LIZIZ().LIZ(this.mHandler, new ACallableS423S0100000_36(douLabType, 21), douLabType.ordinal());
        }
        DouLabType douLabType2 = DouLabType.OUTER;
        C1008460cEz.LIZIZ().LIZ(this.mHandler, new ACallableS423S0100000_36(douLabType2, 21), douLabType2.ordinal());
        return true;
    }

    @Override // X.C0G80, com.bytedance.common.utility.collection.WeakHandler.IHandler
    public final void handleMsg(Message message) {
        Object obj;
        boolean z;
        List<InterfaceC410620Fwf> list;
        Object objFromJson;
        if (this.a) {
            this.mIsLoading = false;
        }
        Object obj2 = null;
        if (message != null) {
            obj = message.obj;
        } else {
            obj = null;
        }
        if (obj instanceof Exception) {
            if (DouLabType.INNER.ordinal() == message.what) {
                ArrayList arrayList = new ArrayList();
                for (AbstractC1830570xcy abstractC1830570xcy : C1830670xd8.LIZIZ.values()) {
                    C1830590xd0 c1830590xd0 = C1830590xd0.LIZLLL;
                    String ideaId = abstractC1830570xcy.LIZ();
                    c1830590xd0.getClass();
                    Intrinsics.checkNotNullParameter(ideaId, "ideaId");
                    C1830600xd1 c1830600xd1 = c1830590xd0.LIZ;
                    c1830600xd1.getClass();
                    Keva keva = c1830600xd1.LIZ;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(ideaId);
                    sb.append("_&detail");
                    String string = keva.getString(StringBuilderCache.release(sb), "");
                    if (!TextUtils.isEmpty(string) && (objFromJson = GsonProtectorUtils.fromJson(c1830600xd1.LIZIZ, string, (Class<Object>) Idea.class)) != null) {
                        arrayList.add(objFromJson);
                    }
                }
                if (!arrayList.isEmpty()) {
                    message.obj = new IdeaList((Idea[]) arrayList.toArray(new Idea[0]));
                    z = false;
                }
            }
            Object obj3 = message.obj;
            Intrinsics.checkNotNull(obj3, "null cannot be cast to non-null type java.lang.Exception");
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace((Throwable) obj3);
            if (this.a && (list = this.mNotifyListeners) != null) {
                for (InterfaceC410620Fwf interfaceC410620Fwf : list) {
                    Object obj4 = message.obj;
                    Intrinsics.checkNotNull(obj4, "null cannot be cast to non-null type java.lang.Exception");
                    interfaceC410620Fwf.onFailed((Exception) obj4);
                }
            }
            z = true;
        } else {
            z = false;
        }
        if (!z) {
            if (message != null) {
                obj2 = message.obj;
            }
            Intrinsics.checkNotNull(obj2, "null cannot be cast to non-null type com.ss.android.ugc.aweme.lab.model.data.IdeaList");
            Idea[] ideaArrLJJLIIIJLJLI = ((IdeaList) obj2).LJJLIIIJLJLI();
            if (ideaArrLJJLIIIJLJLI != null) {
                int i = message.what;
                ArrayList arrayList2 = new ArrayList();
                for (Idea idea : ideaArrLJJLIIIJLJLI) {
                    C1830590xd0 c1830590xd02 = C1830590xd0.LIZLLL;
                    c1830590xd02.getClass();
                    Intrinsics.checkNotNullParameter(idea, "idea");
                    Map<String, ? extends AbstractC1830530xcu> map = C1830670xd8.LIZ;
                    AbstractC1830530xcu abstractC1830530xcu = (AbstractC1830530xcu) C1830540xcv.LIZ().get(idea.getIdeaId());
                    if (abstractC1830530xcu != null && abstractC1830530xcu.LIZLLL() && (abstractC1830530xcu.LIZJ() != DouLabType.OUTER || c1830590xd02.LJI(abstractC1830530xcu.LIZ()))) {
                        arrayList2.add(idea);
                    }
                }
                if (i == DouLabType.INNER.ordinal()) {
                    this.c = arrayList2;
                } else if (i == DouLabType.OUTER.ordinal()) {
                    this.d = arrayList2;
                }
            }
        }
        if (this.a) {
            for (Idea idea2 : this.d) {
                idea2.setLabType(DouLabType.OUTER);
                ((ArrayList) this.b.LIZ).add(idea2);
            }
            C1828960xaN c1828960xaN = this.b;
            List<Idea> list2 = this.d;
            c1828960xaN.getClass();
            Intrinsics.checkNotNullParameter(list2, "<set-?>");
            c1828960xaN.LIZJ = list2;
            for (Idea idea3 : this.c) {
                idea3.setLabType(DouLabType.INNER);
                C1830590xd0 c1830590xd03 = C1830590xd0.LIZLLL;
                c1830590xd03.getClass();
                C1830600xd1 c1830600xd12 = c1830590xd03.LIZ;
                c1830600xd12.getClass();
                Keva keva2 = c1830600xd12.LIZ;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append(idea3.getIdeaId());
                sb2.append("_&detail");
                keva2.storeString(StringBuilderCache.release(sb2), GsonProtectorUtils.toJson(c1830600xd12.LIZIZ, idea3));
                ((ArrayList) this.b.LIZ).add(idea3);
            }
            C1828960xaN c1828960xaN2 = this.b;
            List<Idea> list3 = this.c;
            c1828960xaN2.getClass();
            Intrinsics.checkNotNullParameter(list3, "<set-?>");
            c1828960xaN2.LIZIZ = list3;
            handleData(this.b);
            List<InterfaceC410620Fwf> list4 = this.mNotifyListeners;
            if (list4 != null) {
                Iterator<InterfaceC410620Fwf> it = list4.iterator();
                while (it.hasNext()) {
                    it.next().onSuccess();
                }
                return;
            }
            return;
        }
        this.a = true;
    }
}
