package X;

import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.livesdk.dislike.NotificationSettingBottomDialog;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0mdG, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1407910mdG {
    public String LIZ;
    public String LIZIZ;
    public Long LIZJ;
    public String LIZLLL;
    public ImageModel LJ;

    public final NotificationSettingBottomDialog LIZ() {
        NotificationSettingBottomDialog.Companion.getClass();
        Intrinsics.checkNotNullParameter(this, "builder");
        NotificationSettingBottomDialog notificationSettingBottomDialog = new NotificationSettingBottomDialog();
        notificationSettingBottomDialog.nickName = this.LIZLLL;
        notificationSettingBottomDialog.enterFrom = this.LIZ;
        notificationSettingBottomDialog.status = this.LIZJ;
        notificationSettingBottomDialog.authorId = this.LIZIZ;
        notificationSettingBottomDialog.avatar = this.LJ;
        return notificationSettingBottomDialog;
    }
}
