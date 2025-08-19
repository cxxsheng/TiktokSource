package Y;

import X.C0BCD;
import X.C0BCF;
import X.C0BCH;
import X.C0XNL;
import android.view.View;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.emoji.model.Emoji;
import com.ss.android.ugc.aweme.emoji.similaremoji.SimilarEmojiStruct;
import com.ss.android.ugc.aweme.emoji.store.store.search.ui.StoreSearchSingleResultVh;
import com.ss.android.ugc.aweme.emoji.utils.EmojiColumnsHelper;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes52.dex */
public class ACListenerS4S0202000_6 implements View.OnClickListener {
    public final int $t;
    public int i2;
    public int i3;
    public Object l0;
    public Object l1;

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        switch (this.$t) {
            case 0:
                onClick$0(this, view);
                break;
            case 1:
                onClick$1(this, view);
                break;
        }
    }

    public static final void onClick$0(ACListenerS4S0202000_6 aCListenerS4S0202000_6, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$0(aCListenerS4S0202000_6, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS4S0202000_6.class.getName());
            LIZ$0(aCListenerS4S0202000_6, view);
        }
    }

    public static final void onClick$1(ACListenerS4S0202000_6 aCListenerS4S0202000_6, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$1(aCListenerS4S0202000_6, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS4S0202000_6.class.getName());
            LIZ$1(aCListenerS4S0202000_6, view);
        }
    }

    public static void LIZ$0(ACListenerS4S0202000_6 aCListenerS4S0202000_6, View view) {
        String simpleName;
        C0BCF c0bcf = ((C0BCH) aCListenerS4S0202000_6.l0).a;
        Intrinsics.checkNotNull(view);
        c0bcf.LIZIZ(view, (SimilarEmojiStruct) aCListenerS4S0202000_6.l1, (aCListenerS4S0202000_6.i2 * EmojiColumnsHelper.LIZLLL(0, 0)) + aCListenerS4S0202000_6.i3);
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS4S0202000_6.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.em.similaremoji.EmojiSimilarEmojiVh$bind$1$1", "com_ss_android_ugc_aweme_emoji_similaremoji_EmojiSimilarEmojiVh$bind$1$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$1(ACListenerS4S0202000_6 aCListenerS4S0202000_6, View view) {
        String simpleName;
        C0BCD c0bcd = ((StoreSearchSingleResultVh) aCListenerS4S0202000_6.l0).a;
        Intrinsics.checkNotNull(view);
        c0bcd.LIZ((aCListenerS4S0202000_6.i2 * EmojiColumnsHelper.LIZLLL(0, 0)) + aCListenerS4S0202000_6.i3, view, (Emoji) aCListenerS4S0202000_6.l1);
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS4S0202000_6.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.em.sto.sto.sea.ui.StoreSearchSingleResultVh$bind$1$1", "com_ss_android_ugc_aweme_emoji_store_store_search_ui_StoreSearchSingleResultVh$bind$1$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public ACListenerS4S0202000_6(Object obj, Object obj2, int i, int i2, int i3) {
        this.$t = i3;
        this.l0 = obj;
        this.l1 = obj2;
        this.i2 = i;
        this.i3 = i2;
    }
}
