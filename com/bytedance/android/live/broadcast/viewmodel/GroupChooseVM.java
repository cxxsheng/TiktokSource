package com.bytedance.android.live.broadcast.viewmodel;

import X.C0QQ8;
import X.C0QQ9;
import X.C0QQA;
import X.C0QQB;
import X.C1463590o54;
import X.C1606420rnR;
import X.C1606450rnU;
import X.C1627510sLS;
import X.C1838850xqK;
import X.C212767188c;
import X.C212768188d;
import X.C289810BHk;
import X.C951570alE;
import X.InterfaceC1162204Zt;
import X.InterfaceC1485280oe3;
import Y.AActionS602S0100000_43;
import Y.AConsumerS130S0100000_43;
import android.content.Context;
import com.bytedance.android.live.network.LiveClient;
import com.bytedance.android.live.user.IUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.announcement.AnnouncementApi;
import com.bytedance.android.livesdk.sharedpref.LivePluginProperties;
import com.bytedance.memoryx.StringBuilderCache;
import io.reactivex.disposables.Disposable;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS298S0000000_2;
import kotlin.jvm.internal.AFLambdaS390S0000000_32;
import kotlin.jvm.internal.ALambdaS119S0400000_43;
import kotlin.jvm.internal.ALambdaS914S0100000_30;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* loaded from: classes39.dex */
public final class GroupChooseVM extends C1627510sLS {
    public static final /* synthetic */ KProperty<Object>[] i;
    public final Context b;
    public final C289810BHk c;
    public final List<C212768188d> d;
    public final Lazy e;
    public Disposable f;
    public final C951570alE g;
    public final C951570alE h;

    public final InterfaceC1162204Zt<C212767188c> getState() {
        return (InterfaceC1162204Zt) this.g.LIZ(this, i[0]);
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(GroupChooseVM.class, "state", "getState()Lcom/bytedance/live/datacontext/IMutableNonNull;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(GroupChooseVM.class, "dismiss", "getDismiss()Lcom/bytedance/live/datacontext/IEventMember;", 0);
        Reflection.property1(propertyReference1Impl2);
        i = new KProperty[]{propertyReference1Impl, propertyReference1Impl2};
    }

    public final void Zk1(C0QQA intent) {
        InterfaceC1485280oe3 interfaceC1485280oe3User;
        Intrinsics.checkNotNullParameter(intent, "intent");
        Object currentUserIdStr = null;
        boolean z = true;
        if (intent instanceof C0QQ9) {
            List<C212768188d> list = getState().getValue().LIZ;
            if (list != null) {
                Iterator<T> it = list.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    Object next = it.next();
                    if (((C212768188d) next).LIZJ == ((C0QQ9) intent).LIZ) {
                        currentUserIdStr = next;
                        break;
                    }
                }
                C212768188d c212768188d = (C212768188d) currentUserIdStr;
                if (c212768188d != null) {
                    c212768188d.LIZIZ = true;
                    getState().setValue(getState().getValue());
                    return;
                }
                return;
            }
            return;
        }
        if (intent instanceof C0QQB) {
            List<C212768188d> list2 = getState().getValue().LIZ;
            if (list2 != null) {
                Iterator<T> it2 = list2.iterator();
                while (true) {
                    if (!it2.hasNext()) {
                        break;
                    }
                    Object next2 = it2.next();
                    if (((C212768188d) next2).LIZJ == ((C0QQB) intent).LIZ) {
                        currentUserIdStr = next2;
                        break;
                    }
                }
                C212768188d c212768188d2 = (C212768188d) currentUserIdStr;
                if (c212768188d2 != null) {
                    c212768188d2.LIZIZ = false;
                    getState().setValue(getState().getValue());
                    return;
                }
                return;
            }
            return;
        }
        if (intent instanceof C0QQ8) {
            ArrayList arrayList = new ArrayList();
            HashSet<String> hashSetLIZ = LivePluginProperties.LJIL.LIZ();
            StringBuilder sb = new StringBuilder();
            List<C212768188d> list3 = getState().getValue().LIZ;
            if (list3 != null) {
                for (Object obj : list3) {
                    if (((C212768188d) obj).LIZIZ) {
                        if (obj != null) {
                            List<C212768188d> list4 = getState().getValue().LIZ;
                            if (list4 != null) {
                                for (C212768188d c212768188d3 : list4) {
                                    if (c212768188d3.LIZIZ) {
                                        arrayList.add(new C1838850xqK(c212768188d3.LIZLLL, c212768188d3.LIZJ, c212768188d3.LIZ));
                                        hashSetLIZ.add(String.valueOf(c212768188d3.LIZJ));
                                        if (z) {
                                            sb.append(String.valueOf(c212768188d3.LIZJ));
                                            z = false;
                                        } else {
                                            StringBuilder sb2 = StringBuilderCache.get();
                                            sb2.append('|');
                                            sb2.append(c212768188d3.LIZJ);
                                            sb.append(StringBuilderCache.release(sb2));
                                        }
                                    } else {
                                        hashSetLIZ.remove(String.valueOf(c212768188d3.LIZJ));
                                    }
                                }
                            }
                            long j = this.c.LIZ;
                            ALambdaS119S0400000_43 aLambdaS119S0400000_43 = new ALambdaS119S0400000_43(this, (GroupChooseVM) arrayList, (ArrayList<C1838850xqK>) sb, (StringBuilder) hashSetLIZ, (HashSet<String>) 2);
                            IUserService iUserService = (IUserService) ServiceManager.getService(IUserService.class);
                            if (iUserService != null && (interfaceC1485280oe3User = iUserService.user()) != null) {
                                currentUserIdStr = interfaceC1485280oe3User.getCurrentUserIdStr();
                            }
                            Disposable disposable = this.f;
                            if (disposable != null) {
                                disposable.dispose();
                            }
                            this.f = ((AnnouncementApi) LiveClient.get().getService(AnnouncementApi.class)).sendLiveAppointment(j, String.valueOf(currentUserIdStr)).subscribe(new AConsumerS130S0100000_43((Function1) new ALambdaS914S0100000_30(aLambdaS119S0400000_43, (Function1<? super C1463590o54, Unit>) 302), 91));
                            return;
                        }
                        return;
                    }
                }
                return;
            }
            return;
        }
        throw new NoWhenBranchMatchedException();
    }

    public GroupChooseVM(Context context, C289810BHk announceInfoItem, List<C212768188d> groupInfos) throws Throwable {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(announceInfoItem, "announceInfoItem");
        Intrinsics.checkNotNullParameter(groupInfos, "groupInfos");
        this.b = context;
        this.c = announceInfoItem;
        this.d = groupInfos;
        this.e = LazyKt__LazyJVMKt.lazy(AFLambdaS298S0000000_2.get$arr$(14));
        this.g = C1606420rnR.LIZ(this, new C212767188c(), AFLambdaS390S0000000_32.get$arr$(332));
        this.h = C1606450rnU.LIZ(this, AFLambdaS390S0000000_32.get$arr$(329));
        getState().getValue().LIZ = groupInfos;
        Yk1().subscribe(new AActionS602S0100000_43(this, 2));
    }
}
