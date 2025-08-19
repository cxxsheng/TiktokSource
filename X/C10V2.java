package X;

import android.graphics.drawable.Animatable;
import android.net.Uri;
import android.text.TextUtils;
import android.view.View;
import com.bytedance.lighten.core.ImageInfo;
import com.bytedance.lighten.core.listener.DummyImageDisplayListener;
import com.ss.android.ugc.aweme.profile.model.User;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import org.json.JSONException;

/* renamed from: X.10V2, reason: invalid class name */
/* loaded from: classes33.dex */
public final class C10V2 extends DummyImageDisplayListener {
    public final String LIZIZ;
    public final /* synthetic */ C10V1 LIZJ;
    public final /* synthetic */ int LIZLLL;
    public final /* synthetic */ Integer LJ;

    public C10V2(C10V1 c10v1, int i, Integer num) {
        String uid;
        this.LIZJ = c10v1;
        this.LIZLLL = i;
        this.LJ = num;
        User user = c10v1.LIZ;
        if (user != null) {
            uid = user.getUid();
        } else {
            uid = null;
        }
        this.LIZIZ = uid;
    }

    @Override // com.bytedance.lighten.core.listener.ImageDisplayListener
    public final void onFailed(Uri uri, View view, Throwable th) throws JSONException {
        String uid;
        if (C10W6.LJIIZILJ(this.LIZJ.LIZ)) {
            User user = this.LIZJ.LIZ;
            String message = null;
            if (user != null) {
                uid = user.getUid();
            } else {
                uid = null;
            }
            Pair[] pairArr = new Pair[2];
            pairArr[0] = TuplesKt.to("error_url", String.valueOf(uri));
            if (th != null) {
                message = th.getMessage();
            }
            pairArr[1] = TuplesKt.to("error_desc", String.valueOf(message));
            C540801wx.LIZ("lvideo_profile_background_error_monitor", uid, MapsKt__MapsKt.mapOf(pairArr));
        }
    }

    @Override // com.bytedance.lighten.core.listener.ImageDisplayListener
    public final void onComplete(Uri uri, View view, ImageInfo imageInfo, Animatable animatable) {
        String uid;
        C10V6 c10v6;
        User user = this.LIZJ.LIZ;
        if (user != null) {
            uid = user.getUid();
        } else {
            uid = null;
        }
        if (TextUtils.equals(uid, this.LIZIZ) && (c10v6 = this.LIZJ.LJIIJJI) != null) {
            c10v6.LIZ(this.LIZLLL, this.LJ);
        }
    }
}
