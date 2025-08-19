package X;

import android.app.Activity;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0zHh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1894260zHh {
    public static final String[] LIZ = {"VEVideoPublishEditActivity", "ImageEditingActivity", "VideoPublishActivity", "ChooseMusicActivity", "MvDetailActivity", "ChooseCoverActivity", "XiguaPublishActivity", "LivePublishActivity", "ECommerceVideoPreviewActivity", "ShootingPhotoPreviewActivity", "ECommerceIMVideoPreviewActivity", "ECommerceIMPhotoPreviewActivity", "DynamicVideoRecordActivity", "IMEditActivity", "CloudAlbumDetailActivity", "CloseFriendsActivity", "AssistantActivity", "InfiniMomentEditActivity"};

    @JvmStatic
    public static final boolean LIZ() {
        Activity topActivity = ActivityStack.getTopActivity();
        for (String str : LIZ) {
            String localClassName = topActivity.getLocalClassName();
            Intrinsics.checkNotNullExpressionValue(localClassName, "getLocalClassName(...)");
            if (StringsKt__StringsKt.contains((CharSequence) localClassName, (CharSequence) str, true)) {
                return true;
            }
        }
        return false;
    }
}
