package com.bytedance.android.livesdk.ktvimpl.ktvroom.view.singer;

import X.AbstractC650230PVq;
import X.C0XNL;
import X.C1472005il;
import X.C1615680s2N;
import X.C1621630sBy;
import X.C269880Ab9;
import X.C270760AcZ;
import X.C274780Aj3;
import X.C297100Bdx;
import X.C442650HHg;
import X.C668970Q5s;
import X.InterfaceC281100AtF;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.android.live.ktv.common.model.api.SingingHotResultRankType;
import com.bytedance.android.live.ktv.common.util.KtvSettingHelper;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.config.KtvSingHotConfig;
import com.bytedance.android.livesdk.config.KtvSingRankConfig;
import com.bytedance.android.livesdk.ktvimpl.base.logger.KtvLoggerHelper;
import com.bytedance.android.livesdk.ktvimpl.ktvroom.viewmodel.KtvRoomViewModel;
import com.bytedance.android.livesdk.log.MiddlewareLiveLogger;
import com.bytedance.android.livesdk.schema.interfaces.IBaseLiveActionHandler;
import com.bytedance.android.livesdk.widget.GradientTextView;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes52.dex */
public final class KtvRoomSingEndedFeedbackViewV1 extends ConstraintLayout implements View.OnClickListener, InterfaceC281100AtF {
    public KtvRoomViewModel a;
    public final HSImageView b;
    public final TextView c;
    public final TextView d;
    public final TextView e;
    public final TextView f;
    public final TextView g;
    public final GradientTextView h;
    public final GradientTextView i;
    public C297100Bdx j;
    public boolean k;

    @Override // X.InterfaceC281100AtF
    public void setKtvRoomViewModel(KtvRoomViewModel ktvRoomViewModel) {
        this.a = ktvRoomViewModel;
    }

    public static String D1(C297100Bdx c297100Bdx) {
        if (c297100Bdx != null) {
            if (c297100Bdx.LIZLLL() == 0) {
                return "99+";
            }
            return Long.valueOf(c297100Bdx.LIZLLL()).toString();
        }
        return null;
    }

    private final void setSingerAvatar(IBaseUser iBaseUser) {
        IImageModel avatarThumb;
        C1615680s2N c1615680s2NLJIIJJI = C1615680s2N.LJIIJJI(getContext());
        if (iBaseUser != null) {
            avatarThumb = iBaseUser.getAvatarThumb();
        } else {
            avatarThumb = null;
        }
        c1615680s2NLJIIJJI.LJI = avatarThumb;
        c1615680s2NLJIIJJI.LJIIJ();
        c1615680s2NLJIIJJI.LJFF(this.b);
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            E1(this, view);
        } else {
            OperateMonitor.onClick(view, KtvRoomSingEndedFeedbackViewV1.class.getName());
            E1(this, view);
        }
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.li.ktv.ktv1.v.singer.KtvRoomSingEndedFeedbackViewV1", "com_bytedance_android_livesdk_ktvimpl_ktvroom_view_singer_KtvRoomSingEndedFeedbackViewV1_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // X.InterfaceC281100AtF
    public final void LJLZ(boolean z) {
        if (!z) {
            this.e.setVisibility(0);
            this.e.setText(C1621630sBy.LJJIII(R.string.__res_0x7f119ec0));
            this.e.setClickable(true);
            ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this.e, "alpha", 0.0f, 1.0f);
            objectAnimatorOfFloat.setDuration(300L);
            objectAnimatorOfFloat.start();
            return;
        }
        this.e.setText(C1621630sBy.LJJIII(R.string.__res_0x7f119ec1));
        this.e.setClickable(false);
    }

    @Override // X.InterfaceC281100AtF
    public final void LLZLLIL(AbstractC650230PVq abstractC650230PVq) {
        C297100Bdx c297100Bdx;
        IBaseUser iBaseUserLJIIIIZZ;
        String nickName;
        String strLJI;
        Long lValueOf;
        String strLJJIII;
        String string;
        IBaseUser iBaseUserLJIIIIZZ2;
        C297100Bdx c297100Bdx2;
        String idString;
        String str;
        String idString2;
        IBaseUser iBaseUserLJIIIIZZ3;
        String idString3 = null;
        if (abstractC650230PVq instanceof C297100Bdx) {
            c297100Bdx = (C297100Bdx) abstractC650230PVq;
        } else {
            c297100Bdx = null;
        }
        this.j = c297100Bdx;
        if (c297100Bdx != null) {
            iBaseUserLJIIIIZZ = c297100Bdx.LJIIIIZZ();
        } else {
            iBaseUserLJIIIIZZ = null;
        }
        setSingerAvatar(iBaseUserLJIIIIZZ);
        TextView textView = this.c;
        C297100Bdx c297100Bdx3 = this.j;
        if (c297100Bdx3 != null && (iBaseUserLJIIIIZZ3 = c297100Bdx3.LJIIIIZZ()) != null) {
            nickName = iBaseUserLJIIIIZZ3.getNickName();
        } else {
            nickName = null;
        }
        textView.setText(nickName);
        TextView textView2 = this.d;
        Object[] objArr = new Object[1];
        C297100Bdx c297100Bdx4 = this.j;
        if (c297100Bdx4 != null) {
            strLJI = c297100Bdx4.LJI();
        } else {
            strLJI = null;
        }
        objArr[0] = strLJI;
        textView2.setText(C1621630sBy.LJJIIJ(R.string.__res_0x7f119ec2, objArr));
        TextView textView3 = this.f;
        Object[] objArr2 = new Object[1];
        C297100Bdx c297100Bdx5 = this.j;
        if (c297100Bdx5 != null) {
            lValueOf = Long.valueOf(c297100Bdx5.LIZIZ());
        } else {
            lValueOf = null;
        }
        objArr2[0] = lValueOf;
        textView3.setText(C1621630sBy.LJJIIJ(R.string.__res_0x7f119ebd, objArr2));
        TextView textView4 = this.g;
        C297100Bdx c297100Bdx6 = this.j;
        if (c297100Bdx6 != null && c297100Bdx6.LJ() == SingingHotResultRankType.DAILY_RANK.ordinal()) {
            strLJJIII = C1621630sBy.LJJIII(R.string.__res_0x7f119ebe);
        } else {
            strLJJIII = C1621630sBy.LJJIII(R.string.__res_0x7f119ec6);
        }
        textView4.setText(strLJJIII);
        GradientTextView gradientTextView = this.h;
        C297100Bdx c297100Bdx7 = this.j;
        if (c297100Bdx7 != null) {
            string = Long.valueOf(c297100Bdx7.LIZJ()).toString();
        } else {
            string = null;
        }
        gradientTextView.setText(string);
        this.i.setText(D1(this.j));
        this.e.setVisibility(8);
        C297100Bdx c297100Bdx8 = this.j;
        if (c297100Bdx8 != null) {
            iBaseUserLJIIIIZZ2 = c297100Bdx8.LJIIIIZZ();
        } else {
            iBaseUserLJIIIIZZ2 = null;
        }
        KtvRoomViewModel ktvRoomViewModel = this.a;
        String str2 = "";
        if (ktvRoomViewModel != null) {
            if (iBaseUserLJIIIIZZ2 == null || (idString2 = iBaseUserLJIIIIZZ2.getIdString()) == null) {
                idString2 = "";
            }
            ktvRoomViewModel.hl1(idString2);
        }
        if (!this.k) {
            KtvRoomViewModel ktvRoomViewModel2 = this.a;
            if (ktvRoomViewModel2 != null && (c297100Bdx2 = this.j) != null && c297100Bdx2.LJIIIIZZ() != null) {
                String userType = ktvRoomViewModel2.jl1();
                IBaseUser iBaseUserLJIIIIZZ4 = c297100Bdx2.LJIIIIZZ();
                if (iBaseUserLJIIIIZZ4 == null || (idString = iBaseUserLJIIIIZZ4.getIdString()) == null) {
                    idString = null;
                }
                IBaseUser iBaseUserLJIIIIZZ5 = c297100Bdx2.LJIIIIZZ();
                String strLIZ = ktvRoomViewModel2.gl1().LIZ();
                if (iBaseUserLJIIIIZZ5 != null) {
                    idString3 = iBaseUserLJIIIIZZ5.getIdString();
                }
                if (Intrinsics.areEqual(strLIZ, idString3)) {
                    str = "anchor";
                } else {
                    str = "guest";
                }
                String songId = String.valueOf(c297100Bdx2.LJFF());
                String strLJI2 = c297100Bdx2.LJI();
                if (strLJI2 == null) {
                    strLJI2 = "";
                }
                String hot = String.valueOf(c297100Bdx2.LIZJ());
                String contributeCount = String.valueOf(c297100Bdx2.LIZIZ());
                String strD1 = D1(c297100Bdx2);
                if (strD1 == null) {
                    strD1 = "99+";
                }
                Intrinsics.checkNotNullParameter(userType, "userType");
                Intrinsics.checkNotNullParameter(songId, "songId");
                Intrinsics.checkNotNullParameter(hot, "hot");
                Intrinsics.checkNotNullParameter(contributeCount, "contributeCount");
                Pair[] pairArr = new Pair[11];
                pairArr[0] = TuplesKt.to("live_type", "voice_live");
                pairArr[1] = TuplesKt.to("function_type", KtvLoggerHelper.LJJIJIIJI(C270760AcZ.LIZJ()));
                pairArr[2] = TuplesKt.to("user_type", userType);
                if (idString != null) {
                    str2 = idString;
                }
                pairArr[3] = TuplesKt.to("to_user_id", str2);
                pairArr[4] = TuplesKt.to("to_user_type", str);
                pairArr[5] = TuplesKt.to("song_id", songId);
                pairArr[6] = TuplesKt.to("song_name", strLJI2);
                pairArr[7] = TuplesKt.to("hotscore", hot);
                pairArr[8] = TuplesKt.to("contribute_ucnt", contributeCount);
                pairArr[9] = TuplesKt.to("daily_rank", strD1);
                pairArr[10] = TuplesKt.to("is_publish_guide", "0");
                MiddlewareLiveLogger.inst().sendLog("ktv_hotscore_result_show", MapsKt__MapsKt.hashMapOf(pairArr), IRoom.class, C274780Aj3.class);
            }
            this.k = true;
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public KtvRoomSingEndedFeedbackViewV1(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // android.view.View
    public final void onVisibilityChanged(View changedView, int i) {
        Intrinsics.checkNotNullParameter(changedView, "changedView");
        super.onVisibilityChanged(changedView, i);
        if (i == 8) {
            this.k = false;
        }
    }

    public static void E1(KtvRoomSingEndedFeedbackViewV1 ktvRoomSingEndedFeedbackViewV1, View view) {
        Integer numValueOf;
        String simpleName;
        C297100Bdx c297100Bdx;
        String idString;
        int iOrdinal;
        int i;
        String idString2;
        String idString3;
        String idString4;
        String str;
        IBaseUser iBaseUserLJIIIIZZ;
        ktvRoomSingEndedFeedbackViewV1.getClass();
        if (view != null) {
            numValueOf = Integer.valueOf(view.getId());
        } else {
            numValueOf = null;
        }
        try {
            if (numValueOf != null && numValueOf.intValue() == R.id.yc8) {
                KtvRoomViewModel ktvRoomViewModel = ktvRoomSingEndedFeedbackViewV1.a;
                if (ktvRoomViewModel != null) {
                    C297100Bdx c297100Bdx2 = ktvRoomSingEndedFeedbackViewV1.j;
                    String str2 = "";
                    if (c297100Bdx2 == null || (iBaseUserLJIIIIZZ = c297100Bdx2.LJIIIIZZ()) == null || (idString2 = iBaseUserLJIIIIZZ.getIdString()) == null) {
                        idString2 = "";
                    }
                    ktvRoomViewModel.dl1(idString2);
                    C297100Bdx c297100Bdx3 = ktvRoomSingEndedFeedbackViewV1.j;
                    if (c297100Bdx3 != null) {
                        String userType = ktvRoomViewModel.jl1();
                        IBaseUser iBaseUserLJIIIIZZ2 = c297100Bdx3.LJIIIIZZ();
                        if (iBaseUserLJIIIIZZ2 == null || (idString3 = iBaseUserLJIIIIZZ2.getIdString()) == null) {
                            idString3 = null;
                        }
                        IBaseUser iBaseUserLJIIIIZZ3 = c297100Bdx3.LJIIIIZZ();
                        String strLIZ = ktvRoomViewModel.gl1().LIZ();
                        if (iBaseUserLJIIIIZZ3 != null) {
                            idString4 = iBaseUserLJIIIIZZ3.getIdString();
                        } else {
                            idString4 = null;
                        }
                        if (Intrinsics.areEqual(strLIZ, idString4)) {
                            str = "anchor";
                        } else {
                            str = "guest";
                        }
                        String songId = String.valueOf(c297100Bdx3.LJFF());
                        String strLJI = c297100Bdx3.LJI();
                        if (strLJI == null) {
                            strLJI = "";
                        }
                        String hot = String.valueOf(c297100Bdx3.LIZJ());
                        String contributeCount = String.valueOf(c297100Bdx3.LIZIZ());
                        String strD1 = D1(c297100Bdx3);
                        if (strD1 == null) {
                            strD1 = "99+";
                        }
                        Intrinsics.checkNotNullParameter(userType, "userType");
                        Intrinsics.checkNotNullParameter(songId, "songId");
                        Intrinsics.checkNotNullParameter(hot, "hot");
                        Intrinsics.checkNotNullParameter(contributeCount, "contributeCount");
                        Pair[] pairArr = new Pair[10];
                        pairArr[0] = TuplesKt.to("live_type", "voice_live");
                        pairArr[1] = TuplesKt.to("function_type", KtvLoggerHelper.LJJIJIIJI(C270760AcZ.LIZJ()));
                        pairArr[2] = TuplesKt.to("user_type", userType);
                        if (idString3 != null) {
                            str2 = idString3;
                        }
                        pairArr[3] = TuplesKt.to("to_user_id", str2);
                        pairArr[4] = TuplesKt.to("to_user_type", str);
                        pairArr[5] = TuplesKt.to("song_id", songId);
                        pairArr[6] = TuplesKt.to("song_name", strLJI);
                        pairArr[7] = TuplesKt.to("hotscore", hot);
                        pairArr[8] = TuplesKt.to("contribute_ucnt", contributeCount);
                        pairArr[9] = TuplesKt.to("daily_rank", strD1);
                        MiddlewareLiveLogger.inst().sendLog("ktv_hotscore_result_follow", MapsKt__MapsKt.hashMapOf(pairArr), IRoom.class, C274780Aj3.class);
                    }
                }
            } else {
                if (numValueOf != null) {
                    if (numValueOf.intValue() != R.id.yc4 && numValueOf.intValue() != R.id.yc3) {
                        if ((numValueOf.intValue() == R.id.yc_ || numValueOf.intValue() == R.id.yc6) && ktvRoomSingEndedFeedbackViewV1.a != null) {
                            C297100Bdx c297100Bdx4 = ktvRoomSingEndedFeedbackViewV1.j;
                            if (c297100Bdx4 != null) {
                                iOrdinal = c297100Bdx4.LJ();
                            } else {
                                iOrdinal = SingingHotResultRankType.DAILY_RANK.ordinal();
                            }
                            Lazy lazy = KtvSettingHelper.LJJLIIIJJIZ;
                            if (((KtvSingRankConfig) lazy.getValue()).getRankType() == 0) {
                                i = 0;
                            } else if (iOrdinal == SingingHotResultRankType.DAILY_RANK.ordinal()) {
                                i = 1;
                            } else {
                                i = 2;
                            }
                            String strLIZIZ = C1472005il.LIZIZ(((KtvSingRankConfig) lazy.getValue()).getSingingRankSchema(), MapsKt__MapsKt.mapOf(TuplesKt.to("ktv_rank_tab", String.valueOf(i)), TuplesKt.to("enter_from", "result")));
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("schemaUrl:");
                            sb.append(strLIZIZ);
                            String strRelease = StringBuilderCache.release(sb);
                            String strLIZIZ2 = C269880Ab9.LIZIZ();
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append(strRelease);
                            sb2.append(", invoke class :");
                            sb2.append(KtvRoomViewModel.class.getSimpleName());
                            ALogger.i(strLIZIZ2, StringBuilderCache.release(sb2));
                            ((IBaseLiveActionHandler) ServiceManager.LJIIJ(IBaseLiveActionHandler.class)).handle(C442650HHg.LIZ(), strLIZIZ);
                        }
                    } else {
                        simpleName = null;
                        if (!((Boolean) C668970Q5s.v1.getValue(null, C668970Q5s.LIZ[358])).booleanValue() && ktvRoomSingEndedFeedbackViewV1.a != null && (c297100Bdx = ktvRoomSingEndedFeedbackViewV1.j) != null) {
                            String strLIZIZ3 = C269880Ab9.LIZIZ();
                            StringBuilder sb3 = StringBuilderCache.get();
                            sb3.append("openSingleContributionRank");
                            sb3.append(", invoke class :");
                            sb3.append(C297100Bdx.class.getSimpleName());
                            ALogger.i(strLIZIZ3, StringBuilderCache.release(sb3));
                            IBaseUser iBaseUserLJIIIIZZ4 = c297100Bdx.LJIIIIZZ();
                            if (iBaseUserLJIIIIZZ4 == null || (idString = iBaseUserLJIIIIZZ4.getIdString()) == null) {
                                idString = "0";
                            }
                            String strLIZIZ4 = C1472005il.LIZIZ(((KtvSingHotConfig) KtvSettingHelper.LJJJJLL.getValue()).getSingleSchema(), MapsKt__MapsKt.mapOf(TuplesKt.to("song_id", String.valueOf(c297100Bdx.LJFF())), TuplesKt.to("singer_id", idString), TuplesKt.to("singing_start_time", String.valueOf(c297100Bdx.LJII())), TuplesKt.to("enter_from", "result")));
                            StringBuilder sb4 = StringBuilderCache.get();
                            sb4.append("schemaUrl:");
                            sb4.append(strLIZIZ4);
                            String strRelease2 = StringBuilderCache.release(sb4);
                            String strLIZIZ5 = C269880Ab9.LIZIZ();
                            StringBuilder sb5 = StringBuilderCache.get();
                            sb5.append(strRelease2);
                            sb5.append(", invoke class :");
                            sb5.append(C297100Bdx.class.getSimpleName());
                            ALogger.i(strLIZIZ5, StringBuilderCache.release(sb5));
                            ((IBaseLiveActionHandler) ServiceManager.LJIIJ(IBaseLiveActionHandler.class)).handle(C442650HHg.LIZ(), strLIZIZ4);
                        }
                    }
                }
                if (!ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    String strLIZ2 = v2.LIZ();
                    StringBuilder sb6 = new StringBuilder();
                    sb6.append(System.currentTimeMillis());
                    sb6.append(",2,");
                    sb6.append(ktvRoomSingEndedFeedbackViewV1.toString());
                    sb6.append(',');
                    if (view != null) {
                        simpleName = view.getClass().getSimpleName();
                    }
                    sb6.append(simpleName);
                    sb6.append(',');
                    sb6.append(strLIZ2);
                    C0XNL.LIZJ.LIZ(sb6.toString());
                    return;
                }
                return;
            }
            if (!ReplayContext.LJFF.LIZIZ) {
                return;
            } else {
                return;
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.ktv.ktv1.v.singer.KtvRoomSingEndedFeedbackViewV1", "com_bytedance_android_livesdk_ktvimpl_ktvroom_view_singer_KtvRoomSingEndedFeedbackViewV1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
            return;
        }
        simpleName = null;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public KtvRoomSingEndedFeedbackViewV1(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        ViewGroup.inflate(context, R.layout.__res_0x7f0d3dbb, this);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.yc7);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.b = (HSImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.yc__res_0x7f0a9f48);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.c = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.yc__res_0x7f0a9f4a);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        this.d = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.yc8);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, "findViewById(...)");
        TextView textView = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
        this.e = textView;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView, this);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.yc3);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5, "findViewById(...)");
        TextView textView2 = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5;
        this.f = textView2;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView2, this);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.yc6);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6, "findViewById(...)");
        TextView textView3 = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6;
        this.g = textView3;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView3, this);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.yc4);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7, "findViewById(...)");
        GradientTextView gradientTextView = (GradientTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7;
        this.h = gradientTextView;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(gradientTextView, this);
        gradientTextView.setGradientColor(true, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#FF7B43"), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#FFC163"));
        Drawable drawableLJIIJJI = C1621630sBy.LJIIJJI(R.drawable.__res_0x7f086e32);
        int iLIZIZ = (int) C1621630sBy.LIZIZ(18.0f);
        drawableLJIIJJI.setBounds(0, 0, iLIZIZ, iLIZIZ);
        gradientTextView.setCompoundDrawablePadding((int) C1621630sBy.LIZIZ(5.0f));
        gradientTextView.setCompoundDrawables(drawableLJIIJJI, null, null, null);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.yc_);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8, "findViewById(...)");
        GradientTextView gradientTextView2 = (GradientTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8;
        this.i = gradientTextView2;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(gradientTextView2, this);
        gradientTextView2.setGradientColor(true, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#FF7B43"), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#FFC163"));
    }
}
