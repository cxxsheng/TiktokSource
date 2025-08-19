package X;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import com.ss.android.ugc.aweme.common.ShareContext;
import com.ss.android.ugc.aweme.draft.model.AwemeDraft;
import com.ss.android.ugc.aweme.draft.model.DraftLoadFrom;
import com.ss.android.ugc.aweme.services.composer.feature.FeatureConfig;
import com.ss.android.ugc.aweme.services.composer.feature.edit.PageEditor;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import com.ss.android.ugc.aweme.tools.draftui.draftbox.DraftBoxActivity;
import com.ss.android.ugc.aweme.tools.draftui.draftbox.utils.ReopenRecordNavigator;
import com.ss.android.ugc.aweme.tools.draftui.draftbox.utils.ReopenRecordNavigatorByDataProvider;
import java.util.Map;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0TQ4, reason: invalid class name */
/* loaded from: classes11.dex */
public final class C0TQ4 implements InterfaceC751460TSz {
    public static boolean LIZIZ;
    public static boolean LIZLLL;
    public static final C0TQ4 LIZ = new C0TQ4();
    public static boolean LIZJ = true;

    @Override // X.InterfaceC751460TSz
    public final void LIZ() {
        LIZJ = false;
    }

    public final int LJ() {
        return C19781212Kx.LIZ;
    }

    public final boolean LJI() {
        int i = C19781212Kx.LIZ;
        if (i != 3 && i != 4 && i != 7) {
            return false;
        }
        return true;
    }

    public final void LIZLLL(Map params) {
        Intrinsics.checkNotNullParameter(params, "params");
        final Map<String, String> map = new C426760Ghb(params).LIZ;
        new AbstractC425950GgI(map) { // from class: X.0Gha
            public final Map<String, String> LIZ;

            @Override // X.AbstractC425950GgI
            public final Map<String, String> LIZ() {
                return this.LIZ;
            }

            {
                Intrinsics.checkNotNullParameter(map, "params");
                this.LIZ = map;
            }
        }.LIZIZ("publish").LIZ();
    }

    @Override // X.InterfaceC751460TSz
    public final String LIZJ(int i, String str) {
        return C751200TRz.LJ(i, str);
    }

    @Override // X.InterfaceC751460TSz
    public final void enterDraftBoxPage(Context context, Bundle bundle) {
        Intrinsics.checkNotNullParameter(context, "context");
        DraftBoxActivity.W3(context, bundle);
    }

    public final boolean LJII(VideoPublishEditModel model, ShareContext shareContext) {
        Intrinsics.checkNotNullParameter(model, "model");
        if (shareContext != null || C2268221DjV.LIZ().LJJ().LIZJ(model) || model.isDuet() || Intrinsics.areEqual(model.getRecordModel().isFromFragmentRecordPage(), Boolean.TRUE) || model.isFromCloudAlbum() || model.isDuetSing() || Intrinsics.areEqual(model.getEditReportModel().getShootWay(), "draft_again") || model.isFromPastMemory()) {
            return false;
        }
        return true;
    }

    public final boolean LJIIIIZZ(InterfaceC744940T3x model, ShareContext shareContext) {
        FeatureConfig featureConfig;
        PageEditor pageEditor;
        Intrinsics.checkNotNullParameter(model, "model");
        if (shareContext != null || C2268221DjV.LIZ().LJJ().LIZIZ(model) || model.LJJIIJ() || model.Mm() || model.El() || model.Qr() || Intrinsics.areEqual(model.getEditReportModel().getShootWay(), "draft_again") || model.Kk() || Intrinsics.areEqual(model.getEditReportModel().getEnterMethod(), "album_panel") || ((featureConfig = model.getFeatureConfig()) != null && (pageEditor = featureConfig.getPageEditor()) != null && Intrinsics.areEqual(pageEditor.isForbidBackToRecord(), Boolean.TRUE))) {
            return false;
        }
        return true;
    }

    public final void LJIIIZ(Activity context, AwemeDraft draft, VideoPublishEditModel model, int i) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(draft, "draft");
        Intrinsics.checkNotNullParameter(model, "model");
        new ReopenRecordNavigator(context, draft, model, i).LIZIZ();
    }

    @Override // X.InterfaceC751460TSz
    public final void LIZIZ(Context context, AwemeDraft draft, DraftLoadFrom draftLoadFrom, String str, String str2) {
        DraftLoadFrom draftLoadFrom2 = draftLoadFrom;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(draft, "draft");
        if (draftLoadFrom2 == null) {
            draftLoadFrom2 = new DraftLoadFrom(1, true);
        }
        C751200TRz.LIZIZ(System.currentTimeMillis(), context, draft, draftLoadFrom2, null, str, str2);
    }

    public final void LJFF(Activity context, InterfaceC704170Rcy interfaceC704170Rcy, AwemeDraft draft, InterfaceC744940T3x model, Function0 activityFinisher) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(activityFinisher, "activityFinisher");
        Intrinsics.checkNotNullParameter(draft, "draft");
        Intrinsics.checkNotNullParameter(model, "model");
        new ReopenRecordNavigatorByDataProvider(context, interfaceC704170Rcy, draft, model, activityFinisher).LIZIZ();
    }
}
