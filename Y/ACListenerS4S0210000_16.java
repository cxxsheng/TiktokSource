package Y;

import X.C0QPU;
import X.C0XNL;
import X.C1337670kny;
import X.C1470830oGk;
import X.C1470860oGn;
import X.C1594760rUd;
import X.C1594810rUi;
import X.C1595170rVI;
import X.C19680911sa;
import X.C309320Bxf;
import X.C674850QSi;
import android.content.Context;
import android.view.View;
import com.bytedance.android.gamecp.business.gamedetail.component.officialaccount.AudienceGameOfficialAccountWidget;
import com.bytedance.android.live.core.utils.ToastUtil;
import com.bytedance.android.live.openplatform.api.constant.MountedMiniAppSource;
import com.bytedance.android.livesdk.wrds.syncdata.highlight.HighlightDataCommonPictureText;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.aspect.utils.NoDoubleClickUtils;
import com.ss.android.ugc.aweme.dsp.luna.EnterMiniMethod;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.music.model.Music;
import com.ss.android.ugc.aweme.music.pagedata.MusicDetailFragmentData;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.trends.utils.TrendsDetailMobUtils;
import com.ss.android.ugc.aweme.trends.viewholder.TrendsDetailMusicCardViewHolder;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes9.dex */
public class ACListenerS4S0210000_16 implements View.OnClickListener {
    public final int $t;
    public Object l0;
    public Object l1;
    public boolean z2;

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        switch (this.$t) {
            case 0:
                onClick$0(this, view);
                break;
            case 1:
                onClick$1(this, view);
                break;
            case 2:
                onClick$2(this, view);
                break;
            case 3:
                onClick$3(this, view);
                break;
            case 4:
                onClick$4(this, view);
                break;
        }
    }

    public static final void onClick$0(ACListenerS4S0210000_16 aCListenerS4S0210000_16, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$0(aCListenerS4S0210000_16, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS4S0210000_16.class.getName());
            LIZ$0(aCListenerS4S0210000_16, view);
        }
    }

    public static final void onClick$1(ACListenerS4S0210000_16 aCListenerS4S0210000_16, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$1(aCListenerS4S0210000_16, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS4S0210000_16.class.getName());
            LIZ$1(aCListenerS4S0210000_16, view);
        }
    }

    public static final void onClick$2(ACListenerS4S0210000_16 aCListenerS4S0210000_16, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$2(aCListenerS4S0210000_16, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS4S0210000_16.class.getName());
            LIZ$2(aCListenerS4S0210000_16, view);
        }
    }

    public static final void onClick$3(ACListenerS4S0210000_16 aCListenerS4S0210000_16, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$3(aCListenerS4S0210000_16, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS4S0210000_16.class.getName());
            LIZ$3(aCListenerS4S0210000_16, view);
        }
    }

    public static final void onClick$4(ACListenerS4S0210000_16 aCListenerS4S0210000_16, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$4(aCListenerS4S0210000_16, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS4S0210000_16.class.getName());
            LIZ$4(aCListenerS4S0210000_16, view);
        }
    }

    public static void LIZ$0(ACListenerS4S0210000_16 aCListenerS4S0210000_16, View view) {
        String simpleName;
        String str = ((C19680911sa) aCListenerS4S0210000_16.l0).LIZIZ;
        if (str != null) {
            ((AudienceGameOfficialAccountWidget) aCListenerS4S0210000_16.l1).sendIntent(new C0QPU(aCListenerS4S0210000_16.z2, str));
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS4S0210000_16.toString());
                sb.append(',');
                if (view == null) {
                    simpleName = null;
                } else {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.g.bu.gam2.com3.officialaccount.AudienceGameOfficialAccountWidget$onUpdate$8$1", "com_bytedance_android_gamecp_business_gamedetail_component_officialaccount_AudienceGameOfficialAccountWidget$onUpdate$8$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$3(ACListenerS4S0210000_16 aCListenerS4S0210000_16, View view) {
        String simpleName;
        ((C1470860oGn) aCListenerS4S0210000_16.l0).k.LIZ((C1470830oGk) aCListenerS4S0210000_16.l1, MountedMiniAppSource.ShelfPageCard, aCListenerS4S0210000_16.z2);
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS4S0210000_16.toString());
                sb.append(',');
                if (view == null) {
                    simpleName = null;
                } else {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.l.o.im.min8.she.v.AudienceShelfDisplayItemViewHolder$onBindViewHolder$1", "com_bytedance_android_live_openplatform_impl_miniappaudience_shelf_view_AudienceShelfDisplayItemViewHolder$onBindViewHolder$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$4(ACListenerS4S0210000_16 aCListenerS4S0210000_16, View view) {
        String simpleName;
        ((C1470860oGn) aCListenerS4S0210000_16.l0).k.LIZ((C1470830oGk) aCListenerS4S0210000_16.l1, MountedMiniAppSource.ShelfPageCardActionButton, aCListenerS4S0210000_16.z2);
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS4S0210000_16.toString());
                sb.append(',');
                if (view == null) {
                    simpleName = null;
                } else {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.l.o.im.min8.she.v.AudienceShelfDisplayItemViewHolder$onBindViewHolder$2$1", "com_bytedance_android_live_openplatform_impl_miniappaudience_shelf_view_AudienceShelfDisplayItemViewHolder$onBindViewHolder$2$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$1(ACListenerS4S0210000_16 aCListenerS4S0210000_16, View view) {
        String simpleName;
        TrendsDetailMusicCardViewHolder trendsDetailMusicCardViewHolder = (TrendsDetailMusicCardViewHolder) aCListenerS4S0210000_16.l0;
        boolean z = aCListenerS4S0210000_16.z2;
        Music music = (Music) aCListenerS4S0210000_16.l1;
        trendsDetailMusicCardViewHolder.getClass();
        if (!NoDoubleClickUtils.isDoubleClick(view)) {
            if (z) {
                MusicDetailFragmentData musicDetailFragmentData = new MusicDetailFragmentData(trendsDetailMusicCardViewHolder.q2().getAwemeId());
                C1337670kny c1337670kny = C1337670kny.LIZIZ;
                Context context = trendsDetailMusicCardViewHolder.itemView.getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                EnterMiniMethod.Companion.getClass();
                c1337670kny.LJII(context, music, musicDetailFragmentData, EnterMiniMethod.MUSIC_DETAIL_SNAME);
            } else {
                trendsDetailMusicCardViewHolder.s2(music);
            }
        }
        Lazy lazy = TrendsDetailMobUtils.LIZ;
        TrendsDetailMobUtils.LJIIZILJ((Music) aCListenerS4S0210000_16.l1, ((TrendsDetailMusicCardViewHolder) aCListenerS4S0210000_16.l0).q2(), "song_title");
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS4S0210000_16.toString());
                sb.append(',');
                if (view == null) {
                    simpleName = null;
                } else {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.tre.vie.TrendsDetailMusicCardViewHolder$setClickTitleGotoMiniLunaOrMusicDetail$1", "com_ss_android_ugc_aweme_trends_viewholder_TrendsDetailMusicCardViewHolder$setClickTitleGotoMiniLunaOrMusicDetail$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$2(ACListenerS4S0210000_16 aCListenerS4S0210000_16, View view) {
        String simpleName;
        if (C309320Bxf.LIZIZ(aCListenerS4S0210000_16.z2)) {
            C1594810rUi c1594810rUi = (C1594810rUi) aCListenerS4S0210000_16.l0;
            HighlightDataCommonPictureText highlightDataCommonPictureText = (HighlightDataCommonPictureText) aCListenerS4S0210000_16.l1;
            c1594810rUi.getClass();
            String scene = highlightDataCommonPictureText.getScene();
            if (scene != null) {
                C1595170rVI c1595170rVI = new C1595170rVI(new C674850QSi(scene, highlightDataCommonPictureText.getPinId()));
                c1595170rVI.LIZLLL = true;
                C1594760rUd.LIZ(c1595170rVI);
            }
        } else {
            ToastUtil.centerToast(R.string.__res_0x7f11aa44);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS4S0210000_16.toString());
                sb.append(',');
                if (view == null) {
                    simpleName = null;
                } else {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.int.pin5.bu.com.PinCommonPictureTextView$bind$3", "com_bytedance_android_livesdk_interactivity_pin_business_common_PinCommonPictureTextView$bind$3_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public ACListenerS4S0210000_16(Object obj, Object obj2, boolean z, int i) {
        this.$t = i;
        this.l0 = obj;
        this.l1 = obj2;
        this.z2 = z;
    }
}
