package X;

import android.app.Activity;
import android.content.Context;
import android.net.Uri;
import android.widget.ImageView;
import android.widget.TextView;
import com.bytedance.bdp.bdpbase.util.ActivityUtil;
import com.bytedance.dux.toast.DuxToastV2;
import com.bytedance.timon.permission.storage.TimonMedia;
import com.bytedance.timon.permission.storage.callback.TimonMediaCallback;
import com.bytedance.timon.permission.storage.constant.ResultCode;
import com.bytedance.timon.permission.storage.constant.TimonMediaType;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import com.ss.android.ugc.aweme.sharer.ui.SheetAction;
import java.io.Serializable;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0eN1, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1090320eN1 implements SheetAction {
    public final Map<String, String> a;

    @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
    public final boolean badge() {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
    public final boolean dismissForDisableAction() {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
    public final boolean enable() {
        return true;
    }

    @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
    public final int iconId() {
        return R.drawable.__res_0x7f082b46;
    }

    @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
    public final String key() {
        return "download_qr_code";
    }

    @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
    public final int labelId() {
        return R.string.__res_0x7f1137f5;
    }

    @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
    public final String labelText() {
        return "";
    }

    @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
    public final int thinIconId() {
        return R.drawable.__res_0x7f082b46;
    }

    @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
    public final void setLabel(TextView textView) {
        C0M60.LIZ(this, textView);
    }

    public C1090320eN1(Map<String, String> map) {
        this.a = map;
    }

    @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
    public final void onFirstVisibleToUser(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
    public final void onIconViewAttachedToWindow(ImageView iconView) {
        Intrinsics.checkNotNullParameter(iconView, "iconView");
    }

    @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
    public final void execute(final Context context, SharePackage sharePackage) {
        UrlModel urlModel;
        String uri;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
        Serializable serializable = sharePackage.getExtras().getSerializable("video_cover");
        if ((serializable instanceof UrlModel) && (urlModel = (UrlModel) serializable) != null && (uri = urlModel.getUri()) != null && uri.length() != 0) {
            C538250Kx2 c538250Kx2 = new C538250Kx2(TimonMediaType.IMAGE);
            c538250Kx2.LJ = uri;
            Activity activityIfNecessary = ActivityUtil.getActivityIfNecessary(context);
            if (activityIfNecessary != null) {
                TimonMedia.insertAlbum(activityIfNecessary, c538250Kx2, "ImSaveGroupQRCodeSheetAction", new TimonMediaCallback<Uri>() { // from class: X.0Kw9
                    @Override // com.bytedance.timon.permission.storage.callback.TimonMediaCallback
                    public final void LIZ(int i, Uri uri2, String str) {
                        if (i == ResultCode.RESULT_OK.getValue()) {
                            DuxToastV2 duxToastV2 = DuxToastV2.INSTANCE;
                            Context context2 = context;
                            DuxToastV2.makeShowSystemToast$default(duxToastV2, context2, context2.getString(R.string.__res_0x7f1148c4), null, null, 0, false, null, false, 248, null);
                            Map<String, String> map = this.a;
                            C1849320y7D c1849320y7D = (C1849320y7D) C1866710yZG.LIZLLL();
                            c1849320y7D.LIZ.appendParam(map);
                            C1866710yZG.LJFF("qr_code_save", c1849320y7D.builder());
                            return;
                        }
                        DuxToastV2 duxToastV22 = DuxToastV2.INSTANCE;
                        Context context3 = context;
                        DuxToastV2.makeShowSystemToast$default(duxToastV22, context3, context3.getString(R.string.__res_0x7f1148bb), null, null, 0, false, null, false, 252, null);
                    }
                });
            }
            if (Intrinsics.areEqual(sharePackage.getExtras().getString("common_share_type"), "type_emoji")) {
                C1090310eN0.LIZ(sharePackage, "download_qr_code");
                return;
            } else {
                if (!Intrinsics.areEqual(sharePackage.getExtras().getString("common_share_type"), "type_group")) {
                    return;
                }
                C1090310eN0.LIZIZ(sharePackage, "download_qr_code");
                return;
            }
        }
        DuxToastV2.makeShowSystemToast$default(DuxToastV2.INSTANCE, context, context.getString(R.string.__res_0x7f1148bb), null, null, 0, false, null, false, 252, null);
    }
}
