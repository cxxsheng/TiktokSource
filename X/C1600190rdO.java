package X;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.NinePatchDrawable;
import com.bytedance.android.live.base.model.message.IPrivilegeScreenChatMessage;
import com.bytedance.android.livesdk.chatroom.utils.LiveImageUtils;
import com.ss.android.ugc.aweme.R;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0rdO, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1600190rdO {
    public static final int LIZ = C1621630sBy.LIZJ(2.0f);
    public static final int LIZIZ = C1621630sBy.LIZJ(2.0f);
    public static final int LIZJ = C1621630sBy.LIZJ(8.0f);
    public static final int LIZLLL = C1621630sBy.LIZJ(8.0f);
    public static final int LJ = C1621630sBy.LIZJ(2.0f);
    public static final int LJFF = C1621630sBy.LIZJ(2.0f);
    public static final int LJI = C1621630sBy.LIZJ(16.0f);
    public static final int LJII = C1621630sBy.LIZJ(16.0f);

    public static final Pair<Drawable, Rect> LIZIZ(IPrivilegeScreenChatMessage message) {
        Intrinsics.checkNotNullParameter(message, "message");
        long style = message.getStyle();
        int i = R.drawable.__res_0x7f08600b;
        if (style != 1) {
            if (style == 2) {
                i = R.drawable.__res_0x7f086009;
            } else if (style == 3) {
                i = R.drawable.__res_0x7f086012;
            }
        }
        return new Pair<>(C1621630sBy.LJIIJJI(i), new Rect(LIZJ, LIZ, LIZLLL, LIZIZ));
    }

    public static final Pair<Drawable, Rect> LIZ(Context context, IPrivilegeScreenChatMessage message, int i) {
        int i2;
        float height;
        NinePatchDrawable ninePatchDrawableLJI;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(message, "message");
        if (message.getSkin() != 1) {
            return null;
        }
        long style = message.getStyle();
        if (style == 1) {
            i2 = R.drawable.__res_0x7f08600c;
        } else if (style == 2) {
            i2 = R.drawable.__res_0x7f08600a;
        } else {
            if (style == 3) {
                i2 = R.drawable.__res_0x7f086013;
            }
            return null;
        }
        int i3 = C1600270rdW.LJII;
        if (i == C1600270rdW.LJIIL) {
            return new Pair<>(C1621630sBy.LJIIJJI(i2), new Rect(LJI, LJ, LJII, LJFF));
        }
        Resources resources = context.getResources();
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inScaled = false;
        Bitmap bitmapDecodeResource = BitmapFactory.decodeResource(resources, i2, options);
        if (bitmapDecodeResource == null || bitmapDecodeResource.getWidth() == 0 || bitmapDecodeResource.getHeight() == 0 || (ninePatchDrawableLJI = LiveImageUtils.LJI(bitmapDecodeResource, (height = i / bitmapDecodeResource.getHeight()), true, true)) == null) {
            return null;
        }
        if (!bitmapDecodeResource.isRecycled()) {
            bitmapDecodeResource.recycle();
        }
        float fMax = Math.max(1.0f, height);
        return new Pair<>(ninePatchDrawableLJI, new Rect((int) (LJI * fMax), LJ, (int) (LJII * fMax), LJFF));
    }
}
