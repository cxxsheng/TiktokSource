package X;

import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import com.ss.android.ugc.aweme.aicreation.lora.AiPortraitTaskStatusEnum;
import com.ss.android.ugc.aweme.aigc_kmp.server.model.AiPortraitModelListResponse;
import com.ss.android.ugc.aweme.aigc_kmp.server.model.AiPortraitModelStruct;
import com.ss.android.ugc.aweme.servicimpl.aicreation.lora.multilora.SelectActionType;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.model.AICreationModel;
import com.ss.android.ugc.gamora.recorder.aicreation.AIGCMobUtils;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;

/* renamed from: X.0GRR, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C0GRR extends ViewModel {
    public AICreationModel g;
    public ShortVideoContext h;
    public AiPortraitModelListResponse i;
    public boolean j;
    public int k;
    public int l;
    public String n;
    public String o;
    public int p;
    public final MutableLiveData<ArrayList<C0GRV>> a = new MutableLiveData<>();
    public ArrayList<C0GRV> b = new ArrayList<>();
    public final MutableLiveData<C0GRW> c = new MutableLiveData<>();
    public final MutableLiveData<C408350Ft0> d = new MutableLiveData<>();
    public final MutableLiveData<C0GRS> e = new MutableLiveData<>();
    public ArrayList<C0GRV> f = new ArrayList<>();

    /* renamed from: m, reason: collision with root package name */
    public Boolean f1570m = Boolean.TRUE;
    public final MutableLiveData<C0GRT> q = new MutableLiveData<>();
    public final MutableLiveData<Integer> r = new MutableLiveData<>();

    public static C0GRV bl1(String str, List list) {
        Iterator it = ((ArrayList) list).iterator();
        while (it.hasNext()) {
            C0GRV c0grv = (C0GRV) it.next();
            String modeIdImpl = c0grv.LIZJ.getModeIdImpl();
            if (modeIdImpl != null && modeIdImpl.length() != 0 && StringsKt__StringsJVMKt.equals$default(c0grv.LIZJ.getModeIdImpl(), str, false, 2, null) && c0grv.LIZJ.getTaskStatusImpl() != AiPortraitTaskStatusEnum.AiPortraitFailed.getValue()) {
                return c0grv;
            }
        }
        return null;
    }

    public final void cl1(SelectActionType selectActionType, Integer num) {
        boolean z;
        boolean z2;
        int iIntValue = 0;
        if (this.b.size() - 1 >= this.k) {
            z = true;
        } else {
            z = false;
        }
        if (this.b.size() - 1 >= this.l) {
            z2 = true;
        } else {
            z2 = false;
        }
        MutableLiveData<C0GRW> mutableLiveData = this.c;
        if (num != null) {
            iIntValue = num.intValue();
        }
        mutableLiveData.setValue(new C0GRW(selectActionType, iIntValue, this.b, z, z2));
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x00b1  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void Yk1(android.content.Context r9, boolean r10) {
        /*
            r8 = this;
            java.lang.String r0 = "context"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r9, r0)
            com.ss.android.ugc.aweme.shortvideo.model.AICreationModel r0 = r8.g
            r7 = 0
            if (r0 == 0) goto L2a
            java.lang.String r1 = r0.getAiEntrance()
        Le:
            java.lang.String r0 = r8.n
            com.ss.android.ugc.gamora.recorder.aicreation.AIGCMobUtils.LJIILJJIL(r1, r0)
            r3 = 1
            if (r10 == 0) goto L2c
            java.util.ArrayList<X.0GRV> r0 = r8.b
            int r1 = r0.size()
            int r1 = r1 - r3
            int r0 = r8.l
            if (r1 < r0) goto L2c
            r1 = 2131844763(0x7f115e9b, float:1.9322928E38)
            com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleToastFactory$ToastScene r0 = com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleToastFactory.ToastScene.PUBLISH
            com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleToastFactory.LJ(r9, r1, r0)
            return
        L2a:
            r1 = r7
            goto Le
        L2c:
            int r4 = r8.l
            java.util.ArrayList<X.0GRV> r0 = r8.b
            int r0 = r0.size()
            int r0 = r0 - r3
            int r4 = r4 - r0
            r5 = 0
            if (r4 <= 0) goto L73
            if (r10 == 0) goto L73
            java.util.ArrayList<X.0GRV> r0 = r8.f
            java.util.Iterator r6 = r0.iterator()
            java.lang.String r0 = "iterator(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r6, r0)
        L46:
            boolean r0 = r6.hasNext()
            if (r0 == 0) goto L5e
            java.lang.Object r2 = r6.next()
            java.lang.String r0 = "next(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r2, r0)
            X.0GRV r2 = (X.C0GRV) r2
            r2.LIZ = r5
            r0 = 0
            r2.LIZLLL = r0
            goto L46
        L5e:
            java.util.ArrayList<X.0GRV> r1 = r8.f
            androidx.lifecycle.MutableLiveData<java.util.ArrayList<X.0GRV>> r0 = r8.a
            r0.setValue(r1)
            r8.p = r4
            androidx.lifecycle.MutableLiveData<X.0GRT> r2 = r8.q
            X.0GRT r1 = new X.0GRT
            int r0 = r8.l
            r1.<init>(r5, r0, r3)
            r2.setValue(r1)
        L73:
            androidx.lifecycle.MutableLiveData<java.lang.Integer> r1 = r8.r
            java.lang.Integer r0 = java.lang.Integer.valueOf(r5)
            r1.setValue(r0)
            androidx.lifecycle.MutableLiveData<X.0GRS> r2 = r8.e
            X.0GRS r1 = new X.0GRS
            com.ss.android.ugc.aweme.aigc_kmp.server.model.AiPortraitModelListResponse r0 = r8.i
            if (r0 == 0) goto Lb1
            int r0 = X.C0GHO.LJFF(r0)
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            int r0 = r0.intValue()
            if (r0 <= 0) goto Lb1
            com.ss.android.ugc.aweme.aigc_kmp.server.model.AiPortraitModelListResponse r0 = r8.i
            if (r0 == 0) goto La1
            int r0 = X.C0GHO.LIZ(r0)
            java.lang.Integer r7 = java.lang.Integer.valueOf(r0)
        La1:
            kotlin.jvm.internal.Intrinsics.checkNotNull(r7)
            int r0 = r7.intValue()
            if (r0 <= 0) goto Lb1
        Laa:
            r1.<init>(r10, r4, r3)
            r2.setValue(r1)
            return
        Lb1:
            r3 = 0
            goto Laa
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C0GRR.Yk1(android.content.Context, boolean):void");
    }

    public final boolean Zk1(int i, boolean z) {
        String aiEntrance;
        boolean z2 = false;
        if (i >= this.f.size()) {
            return false;
        }
        C0GRV c0grv = this.f.get(i);
        Intrinsics.checkNotNullExpressionValue(c0grv, "get(...)");
        C0GRV c0grv2 = c0grv;
        boolean z3 = c0grv2.LIZ;
        if (!z3) {
            int i2 = this.p;
            if (i2 <= 0) {
                this.q.setValue(new C0GRT(true, this.l, z));
                return false;
            }
            this.p = i2 - 1;
        } else {
            this.p++;
        }
        boolean z4 = !z3;
        c0grv2.LIZ = z4;
        if (!z4) {
            c0grv2.LIZLLL = 0L;
        } else {
            c0grv2.LIZLLL = System.currentTimeMillis();
            String modeIdImpl = c0grv2.LIZJ.getModeIdImpl();
            AICreationModel aICreationModel = this.g;
            if (aICreationModel != null) {
                aiEntrance = aICreationModel.getAiEntrance();
            } else {
                aiEntrance = null;
            }
            AIGCMobUtils.LJIILLIIL(aiEntrance, this.n, modeIdImpl);
        }
        Iterator<C0GRV> it = this.f.iterator();
        Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
        int i3 = 0;
        while (it.hasNext()) {
            C0GRV next = it.next();
            Intrinsics.checkNotNullExpressionValue(next, "next(...)");
            if (next.LIZ) {
                i3++;
            }
        }
        this.r.setValue(Integer.valueOf(i3));
        MutableLiveData<C0GRT> mutableLiveData = this.q;
        if (this.p <= 0) {
            z2 = true;
        }
        mutableLiveData.setValue(new C0GRT(z2, this.l, true));
        return true;
    }

    public final void al1(List list, boolean z) {
        boolean z2;
        ArrayList<C0GRV> arrayList = new ArrayList<>();
        if (!list.isEmpty()) {
            int size = list.size();
            int i = 0;
            while (true) {
                String str = "";
                if (i >= size) {
                    break;
                }
                if (z) {
                    AiPortraitModelStruct aiPortraitModelStruct = (AiPortraitModelStruct) list.get(i);
                    Iterator<C0GRV> it = this.f.iterator();
                    Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
                    while (it.hasNext()) {
                        C0GRV next = it.next();
                        Intrinsics.checkNotNullExpressionValue(next, "next(...)");
                        C0GRV c0grv = next;
                        if (c0grv.LIZ && StringsKt__StringsJVMKt.equals$default(c0grv.LIZJ.getModeIdImpl(), aiPortraitModelStruct.getModeIdImpl(), false, 2, null)) {
                            z2 = true;
                            break;
                        }
                    }
                    z2 = false;
                } else {
                    z2 = false;
                }
                String modeIdImpl = ((AiPortraitModelStruct) list.get(i)).getModeIdImpl();
                if (modeIdImpl != null) {
                    str = modeIdImpl;
                }
                arrayList.add(new C0GRV(z2, str, (AiPortraitModelStruct) list.get(i)));
                i++;
            }
            arrayList.add(new C0GRV(false, "", new AiPortraitModelStruct(null, null, -1, -1L, 30, null, false, false, null, null, null, -1, false, null, null, null, null, false)));
        }
        this.f = arrayList;
        if (z) {
            int size2 = arrayList.size();
            long createTimeImpl = 0;
            int i2 = -1;
            for (int i3 = 0; i3 < size2; i3++) {
                AiPortraitModelStruct aiPortraitModelStruct2 = this.f.get(i3).LIZJ;
                if (aiPortraitModelStruct2.getCreateTimeImpl() > createTimeImpl) {
                    createTimeImpl = aiPortraitModelStruct2.getCreateTimeImpl();
                    i2 = i3;
                }
            }
            Zk1(i2, false);
        }
    }
}
