package X;

import androidx.fragment.app.FragmentActivity;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.publish.settings.PublishSettingName;
import com.ss.android.ugc.aweme.publish.settingsmanager.bean.DisplayPosition;
import com.ss.android.ugc.aweme.publish.settingsmanager.bean.SettingGroup;
import com.ss.android.ugc.aweme.publish.settingsmanager.monitor.SettingUseDataMonitor;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.aweme.shortvideo.publish.pageparams.publishdata.PublishData;
import com.ss.android.ugc.aweme.shortvideo.ui.common.settingsmanager.items.base.BasePublishSwitchSettingItem;
import com.ss.ugc.aweme.common.CommentSocialModel;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.jvm.internal.ALambdaS26S0010000_16;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0TA0, reason: invalid class name */
/* loaded from: classes11.dex */
public final class C0TA0 extends BasePublishSwitchSettingItem<Object> implements C0TA2 {
    public final C0TA9 LJIIL;
    public final C0TA0 LJIILIIL;
    public final C745340T5l LJIILJJIL;

    @Override // com.ss.android.ugc.aweme.publish.settingsmanager.items.base.BasePublishSettingItem
    public final C0TA2 LJIIZILJ() {
        return this.LJIILIIL;
    }

    @Override // com.ss.android.ugc.aweme.publish.settingsmanager.items.base.BasePublishSettingItem
    public final C0TA9 LJIJ() {
        return this.LJIIL;
    }

    @Override // com.ss.android.ugc.aweme.publish.settingsmanager.items.base.BasePublishSettingItem
    public final SettingUseDataMonitor LJIJJ() {
        return this.LJIILJJIL;
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.ui.common.settingsmanager.items.base.BasePublishSwitchSettingItem
    public final C0TEX LJJIIJ() {
        FragmentActivity activity;
        int i;
        boolean zIsEnableAiClone = C10W6.LIZJ().isEnableAiClone();
        if (zIsEnableAiClone && this.LIZ.getPublishModel().getCommentSocialModel() == null) {
            this.LIZ.getPublishModel().setCommentSocialModel(new CommentSocialModel(null));
            CommentSocialModel commentSocialModel = this.LIZ.getPublishModel().getCommentSocialModel();
            if (commentSocialModel != null) {
                commentSocialModel.setAllowAiClone(Boolean.TRUE);
            }
        }
        C746990TBu c746990TBu = new C746990TBu(R.drawable.__res_0x7f082a3d);
        C0TEZ c0tez = new C0TEZ(new C747570TEa(R.string.__res_0x7f1171b5), null, 6);
        boolean zLJJIJIIJI = LJJIJIIJI(this.LIZ);
        StringBuilder sb = StringBuilderCache.get();
        sb.append(this.LIZIZ.getActivity().getString(R.string.__res_0x7f1171b5));
        if (LJJIJIIJI(this.LIZ)) {
            activity = this.LIZIZ.getActivity();
            i = R.string.__res_0x7f11871c;
        } else {
            activity = this.LIZIZ.getActivity();
            i = R.string.__res_0x7f118713;
        }
        sb.append(activity.getString(i));
        return new C0TEX(c746990TBu, c0tez, null, null, zLJJIJIIJI, new C747580TEb(StringBuilderCache.release(sb)), zIsEnableAiClone, 12);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v2, types: [X.0T5l] */
    public C0TA0(C0TDI params) {
        super(params);
        Intrinsics.checkNotNullParameter(params, "params");
        this.LJIIL = new C0TA9(PublishSettingName.COMMENT_AI_CLONE, new C0TB8() { // from class: X.0TB9
            {
                SettingGroup settingGroup = SettingGroup.AREA_2;
            }
        });
        this.LJIILIIL = this;
        this.LJIILJJIL = new SettingUseDataMonitor() { // from class: X.0T5l
            @Override // com.ss.android.ugc.aweme.publish.settingsmanager.monitor.SettingUseDataMonitor
            public final boolean LIZIZ() {
                return C0TA0.LJJIJIIJI(this.LIZLLL.LIZ);
            }

            @Override // com.ss.android.ugc.aweme.publish.settingsmanager.monitor.SettingUseDataMonitor
            public final Pair<Boolean, String> LIZ() {
                return TuplesKt.to(Boolean.valueOf(C0TA0.LJJIJIIJI(this.LIZLLL.LIZ)), null);
            }
        };
    }

    public static boolean LJJIJIIJI(PublishData publishData) {
        CommentSocialModel commentSocialModel;
        if (!C10W6.LIZJ().isEnableAiClone() || (commentSocialModel = publishData.getPublishModel().getCommentSocialModel()) == null || !Intrinsics.areEqual(commentSocialModel.isAllowAiClone(), Boolean.TRUE)) {
            return false;
        }
        return true;
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.ui.common.settingsmanager.items.base.BasePublishSwitchSettingItem
    public final boolean LJJIIZ(DisplayPosition position, boolean z) {
        FragmentActivity activity;
        int i;
        Intrinsics.checkNotNullParameter(position, "position");
        CommentSocialModel commentSocialModel = this.LIZ.getPublishModel().getCommentSocialModel();
        if (commentSocialModel != null) {
            commentSocialModel.setAllowAiClone(Boolean.valueOf(z));
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append(this.LIZIZ.getActivity().getString(R.string.__res_0x7f1171b5));
        if (LJJIJIIJI(this.LIZ)) {
            activity = this.LIZIZ.getActivity();
            i = R.string.__res_0x7f11871c;
        } else {
            activity = this.LIZIZ.getActivity();
            i = R.string.__res_0x7f118713;
        }
        sb.append(activity.getString(i));
        BasePublishSwitchSettingItem.LJJIII(this, null, false, new C747580TEb(StringBuilderCache.release(sb)), 95);
        CreativeMonitorExperiment.LJII("switch_comment_ai_status", new ALambdaS26S0010000_16(z, 49));
        return true;
    }
}
