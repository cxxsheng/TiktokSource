package com.bytedance.android.live.profile.ui.component;

import X.C1621630sBy;
import X.C945980acD;
import X.C946010acG;
import X.C946100acP;
import X.C951280akl;
import X.C953300ao1;
import X.C953350ao6;
import X.InterfaceC953320ao3;
import X.InterfaceC953360ao7;
import X.InterfaceC954850aqW;
import Y.AConsumerS109S0100000_22;
import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.live.base.model.user.AccountStats;
import com.bytedance.android.live.base.model.user.NewProfileUser;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.LiveCountDisplayUtil;
import com.bytedance.android.live.profile.model.CompareOperation;
import com.bytedance.android.live.profile.ui.base.ComponentType;
import com.bytedance.android.live.profile.ui.component.base.DataAssembler;
import com.bytedance.android.uicomponent.DebouncingOnClickListener;
import com.ss.android.ugc.aweme.R;
import io.reactivex.disposables.Disposable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS853S0100000_22;
import kotlin.jvm.internal.ALambdaS906S0100000_22;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;

/* loaded from: classes16.dex */
public final class ProfileTextInfoComponent extends DataAssembler<C951280akl> {
    public final InterfaceC953360ao7 LJI;
    public Disposable LJII;
    public final Lazy LJIIIIZZ;

    @Override // X.InterfaceC955240ar9
    public final ComponentType getComponentType() {
        return ComponentType.TextInfo.INSTANCE;
    }

    @Override // com.bytedance.android.live.profile.ui.component.base.DataAssembler, X.InterfaceC955240ar9
    public final void LIZJ() {
        super.LIZJ();
        Disposable disposable = this.LJII;
        if (disposable != null) {
            disposable.dispose();
        }
    }

    @Override // com.bytedance.android.live.profile.ui.component.base.DataAssembler, X.InterfaceC955240ar9
    public final void LIZLLL(NewProfileUser user) {
        Intrinsics.checkNotNullParameter(user, "user");
        super.LIZLLL(user);
        if (((InterfaceC954850aqW) this.LJIIIIZZ.getValue()).aa0()) {
            Disposable disposable = this.LJII;
            if (disposable != null) {
                disposable.dispose();
            }
            this.LJII = ((InterfaceC954850aqW) this.LJIIIIZZ.getValue()).getEventHub().LIZ.subscribe(new AConsumerS109S0100000_22((Function1) new ALambdaS906S0100000_22(this, 111), 28));
        }
    }

    @Override // com.bytedance.android.live.profile.ui.component.base.DataAssembler, X.InterfaceC955240ar9
    public final void LJFF(NewProfileUser user) {
        Intrinsics.checkNotNullParameter(user, "user");
        super.LJFF(user);
        Iterator it = ((ArrayList) this.LJFF).iterator();
        while (it.hasNext()) {
            C953300ao1 c953300ao1 = (C953300ao1) it.next();
            InterfaceC953320ao3<T> interfaceC953320ao3 = c953300ao1.LIZLLL;
            if (interfaceC953320ao3 != 0) {
                interfaceC953320ao3.LIZJ(c953300ao1.LIZJ, user, LJIJ().LIZ().y);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0051  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0082  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.String LJJ(com.bytedance.android.live.base.model.user.NewProfileUser r8) {
        /*
            r7 = this;
            com.bytedance.android.live.base.model.user.ProfileFollowInfo r0 = r8.followInfo
            if (r0 != 0) goto L7
            java.lang.String r0 = ""
            return r0
        L7:
            X.0ao8 r0 = new com.bytedance.android.live.core.setting.SettingKey<java.lang.Boolean>() { // from class: X.0ao8
                static {
                    /*
                        X.0ao8 r0 = new X.0ao8
                        r0.<init>()
                        
                        // error: 0x0005: SPUT (r0 I:X.0ao8) X.0ao8.LIZ X.0ao8
                        return
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.C953370ao8.<clinit>():void");
                }

                {
                    /*
                        r3 = this;
                        java.lang.String r2 = "粉丝数格式化开关"
                        java.lang.Boolean r1 = java.lang.Boolean.FALSE
                        java.lang.String r0 = "live_fans_count_format_enable"
                        r3.<init>(r0, r2, r1, r1)
                        return
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.C953370ao8.<init>():void");
                }
            }
            java.lang.Object r0 = r0.getValue()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            if (r0 == 0) goto L65
            X.0ao7 r0 = r7.LJI
            int r1 = r0.getTargetType()
            r0 = 2
            if (r1 == r0) goto L65
            com.bytedance.android.live.base.model.user.ProfileFollowInfo r0 = r8.followInfo
            java.lang.String r6 = "0"
            if (r0 == 0) goto L63
            java.lang.String r5 = r0.getFollowerCountStr()
            if (r5 == 0) goto L63
        L2a:
            com.bytedance.android.live.base.model.user.ProfileFollowInfo r0 = r8.followInfo
            if (r0 == 0) goto L35
            java.lang.String r0 = r0.getFollowingCountStr()
            if (r0 == 0) goto L35
        L34:
            r6 = r0
        L35:
            r0 = 2131862481(0x7f11a3d1, float:1.9358864E38)
            java.lang.String r4 = X.C1621630sBy.LJJIII(r0)
            r0 = 2131862480(0x7f11a3d0, float:1.9358862E38)
            java.lang.String r3 = X.C1621630sBy.LJJIII(r0)
            com.bytedance.android.live.base.model.user.ProfileFollowInfo r0 = r8.followInfo
            r1 = 0
            if (r0 == 0) goto L4d
            boolean r0 = r0.followerCountEnable
            if (r0 != 0) goto L4d
            r1 = 1
        L4d:
            r2 = 32
            if (r1 == 0) goto L82
            java.lang.StringBuilder r0 = com.bytedance.memoryx.StringBuilderCache.get()
            r0.append(r6)
            r0.append(r2)
            r0.append(r4)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r0)
            return r0
        L63:
            r5 = r6
            goto L2a
        L65:
            com.bytedance.android.live.base.model.user.ProfileFollowInfo r0 = r8.followInfo
            long r0 = r0.getFollowerCount()
            java.lang.String r5 = com.bytedance.android.live.core.utils.LiveCountDisplayUtil.LIZ(r0)
            java.lang.String r2 = "getNumberWithChinese(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r5, r2)
            com.bytedance.android.live.base.model.user.ProfileFollowInfo r0 = r8.followInfo
            long r0 = r0.getFollowingCount()
            java.lang.String r0 = com.bytedance.android.live.core.utils.LiveCountDisplayUtil.LIZ(r0)
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r0, r2)
            goto L34
        L82:
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            r1.append(r6)
            r1.append(r2)
            r1.append(r4)
            java.lang.String r0 = " · "
            r1.append(r0)
            r1.append(r5)
            r1.append(r2)
            r1.append(r3)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.profile.ui.component.ProfileTextInfoComponent.LJJ(com.bytedance.android.live.base.model.user.NewProfileUser):java.lang.String");
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.InterfaceC955240ar9
    public final void LJIIIIZZ(final NewProfileUser newUser) {
        View view;
        String strLJJ;
        String strLJJIIJ;
        Intrinsics.checkNotNullParameter(newUser, "newUser");
        ALogger.i("NewUserProfile_ProfilePre", "ProfileTextInfoComponent update");
        StringBuilder sb = new StringBuilder("TextInfo preload: ");
        Collection collection = this.LJFF;
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(collection, 10));
        Iterator it = ((ArrayList) collection).iterator();
        while (it.hasNext()) {
            C953300ao1 c953300ao1 = (C953300ao1) it.next();
            arrayList.add(TuplesKt.to(Integer.valueOf(c953300ao1.LIZ), ((C951280akl) c953300ao1.LIZJ).LIZIZ));
        }
        sb.append(arrayList);
        ALogger.e("NewUserProfile_ProfilePre", sb.toString());
        Iterator it2 = ((ArrayList) this.LJFF).iterator();
        while (it2.hasNext()) {
            C953300ao1 c953300ao12 = (C953300ao1) it2.next();
            C951280akl c951280akl = (C951280akl) c953300ao12.LIZJ;
            int i = c953300ao12.LIZ;
            if (i != 0) {
                strLJJ = "";
                if (i != 1) {
                    if (i == 5) {
                        strLJJ = "SpreadIcon";
                    }
                } else {
                    AccountStats accountStats = newUser.accountStats;
                    if (accountStats != null && (strLJJIIJ = C1621630sBy.LJJIIJ(R.string.__res_0x7f11a7a3, LiveCountDisplayUtil.LIZ(accountStats.anchorTotalIncome))) != null) {
                        strLJJ = strLJJIIJ;
                    }
                }
            } else {
                strLJJ = LJJ(newUser);
            }
            c951280akl.getClass();
            Intrinsics.checkNotNullParameter(strLJJ, "<set-?>");
            c951280akl.LIZIZ = strLJJ;
            if (c953300ao12.LIZLLL != null && ((C951280akl) c953300ao12.LIZJ).LIZIZ.length() == 0) {
                c953300ao12.LIZ(CompareOperation.Remove);
            } else if (c953300ao12.LIZLLL != null && ((C951280akl) c953300ao12.LIZJ).LIZIZ.length() > 0) {
                c953300ao12.LIZ(CompareOperation.Update);
            } else if (c953300ao12.LIZLLL == null && ((C951280akl) c953300ao12.LIZJ).LIZIZ.length() > 0) {
                c953300ao12.LIZ(CompareOperation.Create);
            } else {
                c953300ao12.LIZ(CompareOperation.Nothing);
            }
        }
        StringBuilder sb2 = new StringBuilder("TextInfo update: ");
        Collection collection2 = this.LJFF;
        ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(collection2, 10));
        Iterator it3 = ((ArrayList) collection2).iterator();
        while (it3.hasNext()) {
            C953300ao1 c953300ao13 = (C953300ao1) it3.next();
            arrayList2.add(TuplesKt.to(Integer.valueOf(c953300ao13.LIZ), TuplesKt.to(((C951280akl) c953300ao13.LIZJ).LIZIZ, c953300ao13.LJ.getDesc())));
        }
        sb2.append(arrayList2);
        ALogger.e("NewUserProfile_ProfilePre", sb2.toString());
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(LJIIZILJ());
        Iterator it4 = ((ArrayList) this.LJFF).iterator();
        while (true) {
            InterfaceC953320ao3 interfaceC953320ao3 = null;
            if (!it4.hasNext()) {
                break;
            }
            final C953300ao1 c953300ao14 = (C953300ao1) it4.next();
            int i2 = C953350ao6.LIZ[c953300ao14.LJ.ordinal()];
            if (i2 != 1) {
                if (i2 == 2) {
                    Object obj = c953300ao14.LIZLLL;
                    if ((obj instanceof View) && (view = (View) obj) != null) {
                        LJIIZILJ().addView(view);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view, new DebouncingOnClickListener() { // from class: X.0ao5
                            @Override // com.bytedance.android.uicomponent.DebouncingOnClickListener
                            public final void LIZ(View v) {
                                Intrinsics.checkNotNullParameter(v, "v");
                                this.d.LJIJJLI(v, newUser, c953300ao14.LIZJ);
                            }
                        });
                    }
                    InterfaceC953320ao3<T> interfaceC953320ao32 = c953300ao14.LIZLLL;
                    if (interfaceC953320ao32 != 0) {
                        interfaceC953320ao32.LIZ(c953300ao14.LIZJ, newUser);
                    }
                }
            } else {
                View viewLJIILIIL = LJIILIIL(c953300ao14.LIZIZ, (C946100acP) c953300ao14.LIZJ, newUser);
                DataAssembler.LJIJJ(viewLJIILIIL, newUser, (C946100acP) c953300ao14.LIZJ);
                if (viewLJIILIIL instanceof InterfaceC953320ao3) {
                    interfaceC953320ao3 = (InterfaceC953320ao3) viewLJIILIIL;
                }
                c953300ao14.LIZLLL = interfaceC953320ao3;
            }
        }
        Iterator it5 = ((ArrayList) this.LJFF).iterator();
        while (it5.hasNext()) {
            Object next = it5.next();
            CompareOperation compareOperation = ((C953300ao1) next).LJ;
            if (compareOperation == CompareOperation.Create || compareOperation == CompareOperation.Update) {
                if (next != null) {
                    LJIIZILJ().setVisibility(0);
                    return;
                }
                LJIIZILJ().setVisibility(8);
            }
        }
        LJIIZILJ().setVisibility(8);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ProfileTextInfoComponent(InterfaceC953360ao7 hostBehavior, ViewGroup container) {
        super(hostBehavior, container);
        Intrinsics.checkNotNullParameter(hostBehavior, "hostBehavior");
        Intrinsics.checkNotNullParameter(container, "container");
        this.LJI = hostBehavior;
        this.LJIIIIZZ = LazyKt__LazyJVMKt.lazy(new ALambdaS853S0100000_22(this, 346));
    }

    @Override // com.bytedance.android.live.profile.ui.component.base.DataAssembler
    public final View LJIILJJIL(C946100acP c946100acP, NewProfileUser user) {
        FrameLayout frameLayout;
        String strLJJIIJ;
        C951280akl data = (C951280akl) c946100acP;
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(user, "user");
        int i = data.LIZ;
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    if (i != 5) {
                        frameLayout = null;
                    } else {
                        Context context = LJIIZILJ().getContext();
                        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                        FrameLayout c945980acD = new C945980acD(context);
                        data.LIZIZ = "SpreadIcon";
                        frameLayout = c945980acD;
                    }
                } else {
                    Context context2 = LJIIZILJ().getContext();
                    Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
                    FrameLayout c946010acG = new C946010acG(context2);
                    frameLayout = c946010acG;
                    if (!TextUtils.isEmpty(data.LIZIZ)) {
                        String strReplace$default = StringsKt__StringsJVMKt.replace$default(data.LIZIZ, "\n", " ", false, 4, (Object) null);
                        Intrinsics.checkNotNullParameter(strReplace$default, "<set-?>");
                        data.LIZIZ = strReplace$default;
                        frameLayout = c946010acG;
                    }
                }
            } else {
                Context context3 = LJIIZILJ().getContext();
                Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
                FrameLayout c946010acG2 = new C946010acG(context3);
                AccountStats accountStats = user.accountStats;
                if (accountStats == null || (strLJJIIJ = C1621630sBy.LJJIIJ(R.string.__res_0x7f11a7a3, LiveCountDisplayUtil.LIZ(accountStats.anchorTotalIncome))) == null) {
                    strLJJIIJ = "";
                }
                data.LIZIZ = strLJJIIJ;
                frameLayout = c946010acG2;
            }
        } else {
            Context context4 = LJIIZILJ().getContext();
            Intrinsics.checkNotNullExpressionValue(context4, "getContext(...)");
            C946010acG c946010acG3 = new C946010acG(context4);
            c946010acG3.setCanClick(false);
            String strLJJ = LJJ(user);
            Intrinsics.checkNotNullParameter(strLJJ, "<set-?>");
            data.LIZIZ = strLJJ;
            frameLayout = c946010acG3;
        }
        if (data.LIZIZ.length() == 0) {
            return null;
        }
        return frameLayout;
    }
}
