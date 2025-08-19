package X;

import Y.ACListenerS73S0100000_36;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.core.content.ContextCompat;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.common.utils.UExKt;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.im.sdk.chat.strategy.IconConfig;
import com.ss.android.ugc.aweme.im.sdk.relations.adapter.SchoolDailyShoot;
import com.ss.android.ugc.aweme.im.sdk.relations.core.active.UserActiveStatusManager;
import com.ss.android.ugc.aweme.im.sdk.relations.core.onlinelist.model.BaseInfo;
import com.ss.android.ugc.aweme.im.sdk.relations.core.onlinelist.model.BirthdayInfo;
import com.ss.android.ugc.aweme.im.sdk.relations.core.onlinelist.model.LiveInfo;
import com.ss.android.ugc.aweme.im.sdk.relations.core.onlinelist.model.PromotInfo;
import com.ss.android.ugc.aweme.im.sdk.relations.core.onlinelist.model.RecommendFriendsInfo;
import com.ss.android.ugc.aweme.im.sdk.relations.core.onlinelist.model.SelfRecommendInfo;
import com.ss.android.ugc.aweme.im.sdk.relations.core.onlinelist.model.VirtualAvatarGuide;
import com.ss.android.ugc.aweme.im.sdk.relations.fastreply.SkyLightItemClickExperiment;
import com.ss.android.ugc.aweme.im.service.model.IBusinessData;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0y8N, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1850040y8N {
    public static final List<InterfaceC1850070y8Q<?, ?>> LIZ;

    static {
        ArrayList arrayList = new ArrayList();
        LIZ = arrayList;
        arrayList.add(new InterfaceC1850070y8Q<RecommendFriendsInfo, C1849920y8B>() { // from class: X.0y8O
            @Override // X.InterfaceC1850070y8Q
            public final C1849950y8E LIZ(BaseInfo info, Integer num) {
                Intrinsics.checkNotNullParameter(info, "info");
                if (info instanceof RecommendFriendsInfo) {
                    RecommendFriendsInfo recommendFriendsInfo = (RecommendFriendsInfo) info;
                    if (recommendFriendsInfo.LJIILIIL() != null) {
                        return new C1849950y8E<RecommendFriendsInfo>(recommendFriendsInfo, num) { // from class: X.0y8B
                            @Override // X.C1849950y8E
                            public final void LIZIZ() {
                                RemoteImageView remoteImageViewLIZJ;
                                InterfaceC1849940y8D interfaceC1849940y8D = this.LIZLLL;
                                if (interfaceC1849940y8D != null && (remoteImageViewLIZJ = interfaceC1849940y8D.LIZJ()) != null) {
                                    remoteImageViewLIZJ.setActualImageResource(R.drawable.im_skylight_friend_share_feed);
                                }
                            }

                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(recommendFriendsInfo, num);
                                Intrinsics.checkNotNullParameter(recommendFriendsInfo, "info");
                            }
                        };
                    }
                    return null;
                }
                return null;
            }
        });
        arrayList.add(new InterfaceC1850070y8Q<BaseInfo, C1850000y8J>() { // from class: X.0y8K
            @Override // X.InterfaceC1850070y8Q
            public final C1849950y8E LIZ(BaseInfo info, Integer num) {
                Intrinsics.checkNotNullParameter(info, "info");
                if (!(info instanceof PromotInfo) && !(info instanceof VirtualAvatarGuide)) {
                    return null;
                }
                return new C1849950y8E<BaseInfo>(info, num) { // from class: X.0y8J
                    @Override // X.C1849950y8E
                    public final void LIZIZ() {
                        RemoteImageView remoteImageViewLIZJ;
                        InterfaceC1849940y8D interfaceC1849940y8D = this.LIZLLL;
                        if (interfaceC1849940y8D != null && (remoteImageViewLIZJ = interfaceC1849940y8D.LIZJ()) != null) {
                            C1707880uR5.LJFF(remoteImageViewLIZJ);
                            remoteImageViewLIZJ.setActualImageResource(R.drawable.im_skylight_new_feature);
                        }
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(info, num);
                        Intrinsics.checkNotNullParameter(info, "info");
                    }
                };
            }
        });
        arrayList.add(new InterfaceC1850070y8Q<SelfRecommendInfo, C1849930y8C>() { // from class: X.0y8G
            @Override // X.InterfaceC1850070y8Q
            public final C1849950y8E LIZ(BaseInfo info, Integer num) {
                Intrinsics.checkNotNullParameter(info, "info");
                if (info instanceof SelfRecommendInfo) {
                    return new C1849950y8E<SelfRecommendInfo>((SelfRecommendInfo) info, num) { // from class: X.0y8C
                        @Override // X.C1849950y8E
                        public final void LIZIZ() {
                            AppCompatTextView appCompatTextViewLIZIZ;
                            AppCompatTextView appCompatTextViewLIZIZ2;
                            FrameLayout.LayoutParams layoutParams;
                            RemoteImageView remoteImageViewLIZJ;
                            InterfaceC1849940y8D interfaceC1849940y8D = this.LIZLLL;
                            if (interfaceC1849940y8D != null && (remoteImageViewLIZJ = interfaceC1849940y8D.LIZJ()) != null) {
                                remoteImageViewLIZJ.setVisibility(8);
                            }
                            if (!UserActiveStatusManager.LJIJJ()) {
                                InterfaceC1849940y8D interfaceC1849940y8D2 = this.LIZLLL;
                                if (interfaceC1849940y8D2 != null && (appCompatTextViewLIZIZ2 = interfaceC1849940y8D2.LIZIZ()) != null) {
                                    appCompatTextViewLIZIZ2.setVisibility(0);
                                    appCompatTextViewLIZIZ2.setIncludeFontPadding(false);
                                    appCompatTextViewLIZIZ2.setLines(1);
                                    ViewGroup.LayoutParams layoutParams2 = appCompatTextViewLIZIZ2.getLayoutParams();
                                    if ((layoutParams2 instanceof FrameLayout.LayoutParams) && (layoutParams = (FrameLayout.LayoutParams) layoutParams2) != null) {
                                        layoutParams.width = (int) UExKt.dp(34);
                                        layoutParams.height = (int) UExKt.dp(22);
                                        layoutParams.topMargin = (int) UExKt.dp(50);
                                        layoutParams.bottomMargin = 0;
                                        layoutParams.gravity = 1;
                                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(appCompatTextViewLIZIZ2, layoutParams);
                                    }
                                    appCompatTextViewLIZIZ2.setText(C0FEA.LIZ(R.string.__res_0x7f1145cd));
                                    appCompatTextViewLIZIZ2.setBackground(ContextCompat.getDrawable(appCompatTextViewLIZIZ2.getContext(), R.drawable.im_bg_session_list_stealth_text_with_hint));
                                    return;
                                }
                                return;
                            }
                            InterfaceC1849940y8D interfaceC1849940y8D3 = this.LIZLLL;
                            if (interfaceC1849940y8D3 == null || (appCompatTextViewLIZIZ = interfaceC1849940y8D3.LIZIZ()) == null) {
                                return;
                            }
                            appCompatTextViewLIZIZ.setVisibility(8);
                        }

                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(info, num);
                            Intrinsics.checkNotNullParameter(info, "info");
                        }
                    };
                }
                return null;
            }
        });
        arrayList.add(new InterfaceC1850070y8Q<SchoolDailyShoot, C1850090y8S>() { // from class: X.0y8R
            @Override // X.InterfaceC1850070y8Q
            public final C1849950y8E LIZ(BaseInfo info, final Integer num) {
                Intrinsics.checkNotNullParameter(info, "info");
                if (info instanceof SchoolDailyShoot) {
                    final SchoolDailyShoot schoolDailyShoot = (SchoolDailyShoot) info;
                    return new C1849950y8E<SchoolDailyShoot>(schoolDailyShoot, num) { // from class: X.0y8S
                        @Override // X.C1849950y8E
                        public final void LIZIZ() {
                            RemoteImageView remoteImageViewLIZJ;
                            InterfaceC1849940y8D interfaceC1849940y8D = this.LIZLLL;
                            if (interfaceC1849940y8D != null && (remoteImageViewLIZJ = interfaceC1849940y8D.LIZJ()) != null) {
                                remoteImageViewLIZJ.setActualImageResource(R.drawable.im_skylight_new_feature);
                            }
                        }

                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(schoolDailyShoot, num);
                            Intrinsics.checkNotNullParameter(schoolDailyShoot, "info");
                        }
                    };
                }
                return null;
            }
        });
        arrayList.add(new InterfaceC1850070y8Q<RecommendFriendsInfo, C1849880y87>() { // from class: X.0y8H
            @Override // X.InterfaceC1850070y8Q
            public final C1849950y8E LIZ(BaseInfo info, Integer num) {
                Intrinsics.checkNotNullParameter(info, "info");
                if (info instanceof RecommendFriendsInfo) {
                    RecommendFriendsInfo recommendFriendsInfo = (RecommendFriendsInfo) info;
                    if (recommendFriendsInfo.LJJ()) {
                        return new C1849950y8E<RecommendFriendsInfo>(recommendFriendsInfo, num) { // from class: X.0y87
                            @Override // X.C1849950y8E
                            public final void LIZIZ() {
                                RemoteImageView remoteImageViewLIZJ;
                                InterfaceC1849940y8D interfaceC1849940y8D = this.LIZLLL;
                                if (interfaceC1849940y8D != null && (remoteImageViewLIZJ = interfaceC1849940y8D.LIZJ()) != null) {
                                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(remoteImageViewLIZJ, new ACListenerS73S0100000_36(this, 51));
                                    remoteImageViewLIZJ.setActualImageResource(R.drawable.im_skylight_mention_feed);
                                    C563540Lwj.LIZ(remoteImageViewLIZJ, UExKt.dp(11), UExKt.dp(11), (int) UExKt.dp(6), (int) UExKt.dp(6));
                                }
                            }

                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(recommendFriendsInfo, num);
                                Intrinsics.checkNotNullParameter(recommendFriendsInfo, "info");
                            }
                        };
                    }
                    return null;
                }
                return null;
            }
        });
        arrayList.add(new InterfaceC1850070y8Q<RecommendFriendsInfo, Object>() { // from class: X.0y8P
            @Override // X.InterfaceC1850070y8Q
            public final C1849950y8E LIZ(BaseInfo info, Integer num) {
                Intrinsics.checkNotNullParameter(info, "info");
                if (info instanceof RecommendFriendsInfo) {
                    ((RecommendFriendsInfo) info).LJJI();
                    return null;
                }
                return null;
            }
        });
        arrayList.add(new InterfaceC1850070y8Q<LiveInfo, C1849870y86>() { // from class: X.0y8M
            @Override // X.InterfaceC1850070y8Q
            public final C1849950y8E LIZ(BaseInfo info, Integer num) {
                Intrinsics.checkNotNullParameter(info, "info");
                if (info instanceof LiveInfo) {
                    LiveInfo liveInfo = (LiveInfo) info;
                    if (liveInfo.LJIILJJIL() != null) {
                        return new C1849870y86(liveInfo, num);
                    }
                    return null;
                }
                return null;
            }
        });
        arrayList.add(new InterfaceC1850070y8Q<RecommendFriendsInfo, C1850110y8U>() { // from class: X.0y8X
            @Override // X.InterfaceC1850070y8Q
            public final C1849950y8E LIZ(BaseInfo info, Integer num) {
                IconConfig iconConfig;
                Intrinsics.checkNotNullParameter(info, "info");
                if ((info instanceof BirthdayInfo) && ((RecommendFriendsInfo) info).LJIJI()) {
                    RecommendFriendsInfo recommendFriendsInfo = (RecommendFriendsInfo) info;
                    IBusinessData iBusinessDataLJJJJLL = C1754270vdu.LIZIZ().LJJJJLL("icon_config", new C1730100v0v(null, null, recommendFriendsInfo.LJIIL(), null, Boolean.TRUE, "message_tab_skylight", null, null, null, null, null, null, null, null, false, 65451));
                    if ((iBusinessDataLJJJJLL instanceof IconConfig) && (iconConfig = (IconConfig) iBusinessDataLJJJJLL) != null) {
                        return new C1850100y8T(iconConfig, recommendFriendsInfo, num) { // from class: X.0y8U
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(iconConfig, recommendFriendsInfo, num);
                                Intrinsics.checkNotNullParameter(iconConfig, "icon");
                                Intrinsics.checkNotNullParameter(recommendFriendsInfo, "info");
                            }
                        };
                    }
                    return null;
                }
                return null;
            }
        });
        final boolean z = true;
        arrayList.add(new InterfaceC1850070y8Q<RecommendFriendsInfo, C1850100y8T>(z) { // from class: X.0y8Y
            public final boolean LIZ;

            {
                this.LIZ = z;
            }

            @Override // X.InterfaceC1850070y8Q
            public final C1849950y8E LIZ(BaseInfo info, Integer num) {
                IconConfig iconConfig;
                long jLongValue;
                Intrinsics.checkNotNullParameter(info, "info");
                if (!(info instanceof RecommendFriendsInfo)) {
                    return null;
                }
                if (this.LIZ) {
                    RecommendFriendsInfo recommendFriendsInfo = (RecommendFriendsInfo) info;
                    UserActiveStatusManager userActiveStatusManager = UserActiveStatusManager.LIZ;
                    String strLJIIL = recommendFriendsInfo.LJIIL();
                    if (strLJIIL == null) {
                        strLJIIL = "";
                    }
                    Long lLJIIJ = UserActiveStatusManager.LJIIJ(strLJIIL);
                    if (lLJIIJ != null) {
                        jLongValue = lLJIIJ.longValue();
                    } else {
                        jLongValue = 0;
                    }
                    recommendFriendsInfo.LJJII(jLongValue);
                    if (!((Boolean) UserActiveStatusManager.LJJII(recommendFriendsInfo.LJ()).getFirst()).booleanValue()) {
                        return null;
                    }
                }
                RecommendFriendsInfo recommendFriendsInfo2 = (RecommendFriendsInfo) info;
                IBusinessData iBusinessDataLJJJJLL = C1754270vdu.LIZIZ().LJJJJLL("icon_config", new C1730100v0v(null, null, recommendFriendsInfo2.LJIIL(), null, null, "message_tab_skylight", null, null, null, null, null, null, null, null, false, 65467));
                if (iBusinessDataLJJJJLL instanceof IconConfig) {
                    iconConfig = (IconConfig) iBusinessDataLJJJJLL;
                } else {
                    iconConfig = null;
                }
                return new C1850100y8T(iconConfig, recommendFriendsInfo2, num);
            }
        });
        final boolean z2 = false;
        arrayList.add(new InterfaceC1850070y8Q<RecommendFriendsInfo, C1850100y8T>(z2) { // from class: X.0y8Y
            public final boolean LIZ;

            {
                this.LIZ = z2;
            }

            @Override // X.InterfaceC1850070y8Q
            public final C1849950y8E LIZ(BaseInfo info, Integer num) {
                IconConfig iconConfig;
                long jLongValue;
                Intrinsics.checkNotNullParameter(info, "info");
                if (!(info instanceof RecommendFriendsInfo)) {
                    return null;
                }
                if (this.LIZ) {
                    RecommendFriendsInfo recommendFriendsInfo = (RecommendFriendsInfo) info;
                    UserActiveStatusManager userActiveStatusManager = UserActiveStatusManager.LIZ;
                    String strLJIIL = recommendFriendsInfo.LJIIL();
                    if (strLJIIL == null) {
                        strLJIIL = "";
                    }
                    Long lLJIIJ = UserActiveStatusManager.LJIIJ(strLJIIL);
                    if (lLJIIJ != null) {
                        jLongValue = lLJIIJ.longValue();
                    } else {
                        jLongValue = 0;
                    }
                    recommendFriendsInfo.LJJII(jLongValue);
                    if (!((Boolean) UserActiveStatusManager.LJJII(recommendFriendsInfo.LJ()).getFirst()).booleanValue()) {
                        return null;
                    }
                }
                RecommendFriendsInfo recommendFriendsInfo2 = (RecommendFriendsInfo) info;
                IBusinessData iBusinessDataLJJJJLL = C1754270vdu.LIZIZ().LJJJJLL("icon_config", new C1730100v0v(null, null, recommendFriendsInfo2.LJIIL(), null, null, "message_tab_skylight", null, null, null, null, null, null, null, null, false, 65467));
                if (iBusinessDataLJJJJLL instanceof IconConfig) {
                    iconConfig = (IconConfig) iBusinessDataLJJJJLL;
                } else {
                    iconConfig = null;
                }
                return new C1850100y8T(iconConfig, recommendFriendsInfo2, num);
            }
        });
        arrayList.add(new InterfaceC1850070y8Q<BaseInfo, C1849960y8F>() { // from class: X.0y8I
            @Override // X.InterfaceC1850070y8Q
            public final C1849950y8E LIZ(BaseInfo info, Integer num) {
                Intrinsics.checkNotNullParameter(info, "info");
                return new C1849950y8E<BaseInfo>(info) { // from class: X.0y8F
                    @Override // X.C1849950y8E
                    public final void LIZIZ() {
                        View viewLIZLLL;
                        RemoteImageView remoteImageViewLIZJ;
                        List<View> listLJFF;
                        AppCompatTextView appCompatTextViewLIZIZ;
                        InterfaceC1849940y8D interfaceC1849940y8D = this.LIZLLL;
                        if (interfaceC1849940y8D != null && (appCompatTextViewLIZIZ = interfaceC1849940y8D.LIZIZ()) != null) {
                            C1707880uR5.LIZLLL(appCompatTextViewLIZIZ);
                        }
                        InterfaceC1849940y8D interfaceC1849940y8D2 = this.LIZLLL;
                        if (interfaceC1849940y8D2 != null && (listLJFF = interfaceC1849940y8D2.LJFF()) != null) {
                            for (View view : listLJFF) {
                                if (view != null) {
                                    C1707880uR5.LIZLLL(view);
                                }
                            }
                        }
                        InterfaceC1849940y8D interfaceC1849940y8D3 = this.LIZLLL;
                        if (interfaceC1849940y8D3 != null && (remoteImageViewLIZJ = interfaceC1849940y8D3.LIZJ()) != null) {
                            C1707880uR5.LIZLLL(remoteImageViewLIZJ);
                        }
                        InterfaceC1849940y8D interfaceC1849940y8D4 = this.LIZLLL;
                        if (interfaceC1849940y8D4 != null && (viewLIZLLL = interfaceC1849940y8D4.LIZLLL()) != null) {
                            C1707880uR5.LIZLLL(viewLIZLLL);
                        }
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(info, null);
                        Intrinsics.checkNotNullParameter(info, "info");
                    }
                };
            }
        });
    }

    public static C1849950y8E LIZ(BaseInfo info, Integer num, C1849950y8E c1849950y8E) {
        Intrinsics.checkNotNullParameter(info, "info");
        if (c1849950y8E != null) {
            c1849950y8E.LIZJ();
        }
        Integer numLIZ = SkyLightItemClickExperiment.LIZ();
        if (numLIZ != null && numLIZ.intValue() == 0) {
            return null;
        }
        Iterator it = ((ArrayList) LIZ).iterator();
        while (it.hasNext()) {
            C1849950y8E c1849950y8ELIZ = ((InterfaceC1850070y8Q) it.next()).LIZ(info, num);
            if (c1849950y8ELIZ != null) {
                IMModuleTag iMModuleTag = IMModuleTag.TOP_ONLINE;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("skylight component: ");
                sb.append(c1849950y8ELIZ.LIZJ);
                sb.append(" at ");
                sb.append(num);
                IMLog2.LIZ(iMModuleTag, StringBuilderCache.release(sb), null);
                return c1849950y8ELIZ;
            }
        }
        return null;
    }
}
