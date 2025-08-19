package X;

import android.content.Context;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.android.live.base.model.user.ExtraInfo;
import com.bytedance.android.live.base.model.user.HonorWallElement;
import com.bytedance.android.live.base.model.user.NewProfileUser;
import com.bytedance.android.live.base.model.user.ProfileBusinessArea;
import com.bytedance.android.live.base.model.user.ProfileOpenArea;
import com.bytedance.android.live.base.model.user.SubscribeInfo;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.LayoutParamExtensionsKt;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.android.live.profile.customview.TrapezoidConstraintLayout;
import com.bytedance.android.live.profile.p008enum.TrackArea;
import com.bytedance.android.live.profile.ui.base.ComponentType;
import com.bytedance.android.live.profile.ui.base.ProfileContextKt;
import com.bytedance.android.live.user.IMiddlewareUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.schema.interfaces.IBaseLiveActionHandler;
import com.bytedance.android.livesdk.user.IMiddlewareUserCenter;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.ALambdaS853S0100000_22;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0apO, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C954150apO extends AbstractC954790aqQ {
    public final InterfaceC954850aqW LIZIZ;
    public ViewGroup LIZJ;
    public ViewGroup LIZLLL;
    public HSImageView LJ;
    public LinearLayout LJFF;
    public LinearLayout LJI;
    public TrapezoidConstraintLayout LJII;
    public HSImageView LJIIIIZZ;
    public LinearLayout LJIIIZ;
    public LinearLayout LJIIJ;
    public TrapezoidConstraintLayout LJIIJJI;
    public HSImageView LJIIL;
    public LinearLayout LJIILIIL;
    public LinearLayout LJIILJJIL;
    public final Lazy LJIILL;

    @Override // X.InterfaceC955240ar9
    public final ComponentType getComponentType() {
        return ComponentType.FansClubVip.INSTANCE;
    }

    public C954150apO(C954840aqV profileContext) {
        Intrinsics.checkNotNullParameter(profileContext, "profileContext");
        this.LIZIZ = profileContext;
        this.LJIILL = LazyKt__LazyJVMKt.lazy(new ALambdaS853S0100000_22(this, 351));
    }

    /* JADX WARN: Removed duplicated region for block: B:59:0x00fd  */
    @Override // X.AbstractC954790aqQ, X.InterfaceC955240ar9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJ(X.InterfaceC954800aqR r5) {
        /*
            Method dump skipped, instructions count: 256
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C954150apO.LJ(X.0aqR):void");
    }

    @Override // X.AbstractC954790aqQ, X.InterfaceC955240ar9
    public final void LJFF(NewProfileUser user) {
        ProfileBusinessArea profileBusinessArea;
        List<HonorWallElement> list;
        List listFilterNotNull;
        List<HonorWallElement> listTake;
        String showEvent;
        Map<String, String> showEventParams;
        ExtraInfo extraInfo;
        Map<String, String> showEventParams2;
        String value;
        Intrinsics.checkNotNullParameter(user, "user");
        ProfileOpenArea profileOpenArea = user.openArea;
        if (profileOpenArea != null && (profileBusinessArea = profileOpenArea.businessAreaV3) != null && (list = profileBusinessArea.topElementList) != null && (listFilterNotNull = CollectionsKt___CollectionsKt.filterNotNull(list)) != null && (listTake = CollectionsKt___CollectionsKt.take(listFilterNotNull, 2)) != null) {
            for (HonorWallElement honorWallElement : listTake) {
                String name = honorWallElement.getName();
                if (name != null) {
                    this.LIZIZ.bi(TrackArea.BottomOperatingArea, name);
                }
                if (C954090apI.LIZ.getValue().LIZJ() && (extraInfo = honorWallElement.getExtraInfo()) != null && (showEventParams2 = extraInfo.getShowEventParams()) != null) {
                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                    for (Map.Entry<String, String> entry : showEventParams2.entrySet()) {
                        String key = entry.getKey();
                        if (key != null && key.length() != 0 && (value = entry.getValue()) != null && value.length() != 0) {
                            linkedHashMap.put(entry.getKey(), entry.getValue());
                        }
                    }
                    this.LIZIZ.z10(linkedHashMap);
                }
                ExtraInfo extraInfo2 = honorWallElement.getExtraInfo();
                if (extraInfo2 != null && (showEvent = extraInfo2.getShowEvent()) != null) {
                    ExtraInfo extraInfo3 = honorWallElement.getExtraInfo();
                    if (extraInfo3 != null) {
                        showEventParams = extraInfo3.getShowEventParams();
                    } else {
                        showEventParams = null;
                    }
                    LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                    if (showEventParams != null) {
                        linkedHashMap2.putAll(showEventParams);
                    }
                    this.LIZIZ.sendLog(showEvent, linkedHashMap2, new Object[0]);
                }
            }
        }
    }

    @Override // X.InterfaceC955240ar9
    public final void LJIIIIZZ(NewProfileUser newUser) {
        Intrinsics.checkNotNullParameter(newUser, "newUser");
        ViewGroup viewGroup = this.LIZLLL;
        if (viewGroup != null) {
            viewGroup.setVisibility(8);
        }
        TrapezoidConstraintLayout trapezoidConstraintLayout = this.LJII;
        if (trapezoidConstraintLayout != null) {
            trapezoidConstraintLayout.setVisibility(8);
        }
        TrapezoidConstraintLayout trapezoidConstraintLayout2 = this.LJIIJJI;
        if (trapezoidConstraintLayout2 != null) {
            trapezoidConstraintLayout2.setVisibility(8);
        }
        ViewGroup viewGroup2 = this.LIZLLL;
        if (viewGroup2 != null) {
            viewGroup2.setBackground(null);
        }
        ViewGroup viewGroup3 = this.LIZLLL;
        if (viewGroup3 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewGroup3, null);
        }
        HSImageView hSImageView = this.LJ;
        if (hSImageView != null) {
            C953670aoc.LIZIZ(hSImageView);
            LayoutParamExtensionsKt.LJIILL(hSImageView, -2);
            LayoutParamExtensionsKt.LJIIJ(hSImageView, -2);
        }
        LinearLayout linearLayout = this.LJFF;
        if (linearLayout != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(linearLayout);
        }
        LinearLayout linearLayout2 = this.LJI;
        if (linearLayout2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(linearLayout2);
        }
        TrapezoidConstraintLayout trapezoidConstraintLayout3 = this.LJII;
        if (trapezoidConstraintLayout3 != null) {
            trapezoidConstraintLayout3.reset();
        }
        TrapezoidConstraintLayout trapezoidConstraintLayout4 = this.LJII;
        if (trapezoidConstraintLayout4 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(trapezoidConstraintLayout4, null);
        }
        TrapezoidConstraintLayout trapezoidConstraintLayout5 = this.LJII;
        if (trapezoidConstraintLayout5 != null) {
            LayoutParamExtensionsKt.LJIILL(trapezoidConstraintLayout5, -1);
        }
        HSImageView hSImageView2 = this.LJIIIIZZ;
        if (hSImageView2 != null) {
            C953670aoc.LIZIZ(hSImageView2);
            LayoutParamExtensionsKt.LJIILL(hSImageView2, -2);
            LayoutParamExtensionsKt.LJIIJ(hSImageView2, -2);
        }
        LinearLayout linearLayout3 = this.LJIIIZ;
        if (linearLayout3 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(linearLayout3);
        }
        LinearLayout linearLayout4 = this.LJIIJ;
        if (linearLayout4 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(linearLayout4);
        }
        TrapezoidConstraintLayout trapezoidConstraintLayout6 = this.LJIIJJI;
        if (trapezoidConstraintLayout6 != null) {
            trapezoidConstraintLayout6.reset();
        }
        TrapezoidConstraintLayout trapezoidConstraintLayout7 = this.LJIIJJI;
        if (trapezoidConstraintLayout7 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(trapezoidConstraintLayout7, null);
        }
        TrapezoidConstraintLayout trapezoidConstraintLayout8 = this.LJIIJJI;
        if (trapezoidConstraintLayout8 != null) {
            LayoutParamExtensionsKt.LJIILL(trapezoidConstraintLayout8, -1);
        }
        HSImageView hSImageView3 = this.LJIIL;
        if (hSImageView3 != null) {
            C953670aoc.LIZIZ(hSImageView3);
            LayoutParamExtensionsKt.LJIILL(hSImageView3, -2);
            LayoutParamExtensionsKt.LJIIJ(hSImageView3, -2);
        }
        LinearLayout linearLayout5 = this.LJIILIIL;
        if (linearLayout5 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(linearLayout5);
        }
        LinearLayout linearLayout6 = this.LJIILJJIL;
        if (linearLayout6 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(linearLayout6);
        }
        LIZLLL(newUser);
    }

    public final void LJIIJJI(HonorWallElement honorWallElement) {
        String currentUserIdStr;
        boolean z;
        String scheme;
        InterfaceC954800aqR interfaceC954800aqR;
        Context context;
        IBaseLiveActionHandler iBaseLiveActionHandler;
        Context context2;
        Context context3;
        boolean z2;
        ExtraInfo extraInfo;
        String clickEvent;
        Map<String, String> clickEventParams;
        Context context4;
        boolean z3;
        IMiddlewareUserCenter iMiddlewareUserCenterUser;
        boolean zLJIIJJI = ProfileContextKt.LJIIJJI(this.LIZIZ);
        boolean zLJIIL = ProfileContextKt.LJIIL(this.LIZIZ);
        Intrinsics.checkNotNullParameter(this.LIZIZ, "<this>");
        IMiddlewareUserService iMiddlewareUserService = (IMiddlewareUserService) ServiceManager.getService(IMiddlewareUserService.class);
        Map<String, String> clickEventParams2 = null;
        if (iMiddlewareUserService != null && (iMiddlewareUserCenterUser = iMiddlewareUserService.user()) != null) {
            currentUserIdStr = iMiddlewareUserCenterUser.getCurrentUserIdStr();
        } else {
            currentUserIdStr = null;
        }
        String uid = String.valueOf(currentUserIdStr);
        Intrinsics.checkNotNullParameter(uid, "uid");
        boolean zLIZIZ = C954740aqL.LIZIZ(uid);
        if (zLJIIJJI || (zLJIIL && !zLIZIZ)) {
            z = true;
        } else {
            z = false;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("click type: ");
        sb.append(honorWallElement.getId());
        sb.append(", isTargetAnchor: ");
        sb.append(zLJIIJJI);
        sb.append(", isTargetSelf: ");
        sb.append(zLJIIL);
        sb.append(", isSelfGuest: ");
        sb.append(zLIZIZ);
        sb.append(", showCurrentAnchorPage: ");
        sb.append(z);
        ALogger.i("ProfileFansClubVipComponent", StringBuilderCache.release(sb));
        if (honorWallElement.getId() == HonorWallElement.TYPE_FANS_CLUB && z) {
            InterfaceC954800aqR interfaceC954800aqR2 = this.LIZ;
            if (interfaceC954800aqR2 != null) {
                context4 = interfaceC954800aqR2.getContext();
            } else {
                context4 = null;
            }
            FragmentActivity fragmentActivityLIZIZ = C1295704vQ.LIZIZ(context4);
            if (fragmentActivityLIZIZ != null) {
                InterfaceC954850aqW interfaceC954850aqW = this.LIZIZ;
                SubscribeInfo subscribeInfo = interfaceC954850aqW.I().subscribeInfo;
                if (subscribeInfo != null && subscribeInfo.isMember && !ProfileContextKt.LJIIJJI(this.LIZIZ)) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                interfaceC954850aqW.Le(fragmentActivityLIZIZ, z3);
            }
        } else if (honorWallElement.getId() == HonorWallElement.TYPE_SHOP_FANS_CLUB && z) {
            InterfaceC954800aqR interfaceC954800aqR3 = this.LIZ;
            if (interfaceC954800aqR3 != null) {
                context3 = interfaceC954800aqR3.getContext();
            } else {
                context3 = null;
            }
            FragmentActivity fragmentActivityLIZIZ2 = C1295704vQ.LIZIZ(context3);
            if (fragmentActivityLIZIZ2 != null) {
                InterfaceC954850aqW interfaceC954850aqW2 = this.LIZIZ;
                SubscribeInfo subscribeInfo2 = interfaceC954850aqW2.I().subscribeInfo;
                if (subscribeInfo2 != null && subscribeInfo2.isMember && !ProfileContextKt.LJIIJJI(this.LIZIZ)) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                interfaceC954850aqW2.Le(fragmentActivityLIZIZ2, z2);
            }
        } else if (honorWallElement.getId() == HonorWallElement.TYPE_VIP && z) {
            InterfaceC954800aqR interfaceC954800aqR4 = this.LIZ;
            if (interfaceC954800aqR4 != null) {
                context2 = interfaceC954800aqR4.getContext();
            } else {
                context2 = null;
            }
            FragmentActivity fragmentActivityLIZIZ3 = C1295704vQ.LIZIZ(context2);
            if (fragmentActivityLIZIZ3 != null) {
                this.LIZIZ.Xa(fragmentActivityLIZIZ3, false);
            }
        } else {
            ExtraInfo extraInfo2 = honorWallElement.getExtraInfo();
            if (extraInfo2 != null && (scheme = extraInfo2.getScheme()) != null && scheme.length() != 0 && (interfaceC954800aqR = this.LIZ) != null && (context = interfaceC954800aqR.getContext()) != null && (iBaseLiveActionHandler = (IBaseLiveActionHandler) ServiceManager.getService(IBaseLiveActionHandler.class)) != null) {
                iBaseLiveActionHandler.handle(context, scheme);
            }
        }
        ExtraInfo extraInfo3 = honorWallElement.getExtraInfo();
        if (extraInfo3 != null && extraInfo3.isDismissAfterClick() && !C953280anz.LIZ.getValue().booleanValue()) {
            this.LIZIZ.dismiss();
        }
        ExtraInfo extraInfo4 = honorWallElement.getExtraInfo();
        if (extraInfo4 != null && (clickEvent = extraInfo4.getClickEvent()) != null) {
            ExtraInfo extraInfo5 = honorWallElement.getExtraInfo();
            if (extraInfo5 != null) {
                clickEventParams = extraInfo5.getClickEventParams();
            } else {
                clickEventParams = null;
            }
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            if (clickEventParams != null) {
                linkedHashMap.putAll(clickEventParams);
            }
            this.LIZIZ.sendLog(clickEvent, linkedHashMap, new Object[0]);
        }
        String name = honorWallElement.getName();
        if (name != null) {
            if (C954090apI.LIZ.getValue().LIZIZ() && (extraInfo = honorWallElement.getExtraInfo()) != null) {
                clickEventParams2 = extraInfo.getClickEventParams();
            }
            this.LIZIZ.jb1(name, clickEventParams2);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:186:0x039b  */
    /* JADX WARN: Removed duplicated region for block: B:195:0x03d6  */
    /* JADX WARN: Removed duplicated region for block: B:198:0x03e6  */
    /* JADX WARN: Removed duplicated region for block: B:201:0x03ee  */
    /* JADX WARN: Removed duplicated region for block: B:202:0x03f0  */
    @Override // X.InterfaceC955240ar9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZLLL(com.bytedance.android.live.base.model.user.NewProfileUser r18) {
        /*
            Method dump skipped, instructions count: 1011
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C954150apO.LIZLLL(com.bytedance.android.live.base.model.user.NewProfileUser):void");
    }
}
