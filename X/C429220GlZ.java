package X;

import android.graphics.Bitmap;
import android.os.Bundle;
import androidx.fragment.app.FragmentActivity;
import com.ss.android.ugc.aweme.feed.search_picture.util.FeedSearchPictureHelper$openVisualSearch$1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.GlobalScope;

/* renamed from: X.0GlZ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C429220GlZ {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(FragmentActivity context, Bitmap bitmap, Bundle bundle) {
        Intrinsics.checkNotNullParameter(context, "context");
        Integer numValueOf = null;
        if (context instanceof FragmentActivity) {
            if (bundle.containsKey("item_play_time")) {
                numValueOf = Integer.valueOf(bundle.getInt("item_play_time"));
            }
            BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, null, null, new FeedSearchPictureHelper$openVisualSearch$1(context, bitmap, context, bundle, numValueOf, null), 3, null);
        }
    }
}
