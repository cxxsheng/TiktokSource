package X;

import android.graphics.drawable.Animatable;
import android.net.Uri;
import android.text.TextUtils;
import android.view.View;
import com.bytedance.lighten.core.ImageInfo;
import com.bytedance.lighten.core.listener.DummyImageDisplayListener;
import com.ss.android.ugc.aweme.experiment.ProfileHeaderCoverLoadOpt;
import com.ss.android.ugc.aweme.profile.model.User;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function2;
import org.json.JSONException;

/* renamed from: X.10V3, reason: invalid class name */
/* loaded from: classes33.dex */
public final class C10V3 extends DummyImageDisplayListener {
    public final String LIZIZ;
    public final /* synthetic */ User LIZJ;
    public final /* synthetic */ C10V6 LIZLLL;
    public final /* synthetic */ int LJ;
    public final /* synthetic */ Integer LJFF;
    public final /* synthetic */ Function2<Boolean, String, Unit> LJI;
    public final /* synthetic */ C10V5 LJII;

    @Override // com.bytedance.lighten.core.listener.ImageDisplayListener
    public final void onFailed(Uri uri, View view, Throwable th) throws JSONException {
        String message;
        String uid;
        String message2;
        if (C10W6.LJIIZILJ(this.LIZJ)) {
            User user = this.LIZJ;
            if (user != null) {
                uid = user.getUid();
            } else {
                uid = null;
            }
            Pair[] pairArr = new Pair[2];
            pairArr[0] = TuplesKt.to("error_url", String.valueOf(uri));
            if (th != null) {
                message2 = th.getMessage();
            } else {
                message2 = null;
            }
            pairArr[1] = TuplesKt.to("error_desc", String.valueOf(message2));
            C540801wx.LIZ("lvideo_profile_background_error_monitor", uid, MapsKt__MapsKt.mapOf(pairArr));
        }
        Function2<Boolean, String, Unit> function2 = this.LJI;
        Boolean bool = Boolean.FALSE;
        if (th != null) {
            message = th.getMessage();
        } else {
            message = null;
        }
        function2.invoke(bool, String.valueOf(message));
        if (ProfileHeaderCoverLoadOpt.LIZ()) {
            this.LJII.LIZIZ = null;
        }
    }

    @Override // com.bytedance.lighten.core.listener.ImageDisplayListener
    public final void onComplete(Uri uri, View view, ImageInfo imageInfo, Animatable animatable) {
        String uid;
        C10V6 c10v6;
        User user = this.LIZJ;
        if (user != null) {
            uid = user.getUid();
        } else {
            uid = null;
        }
        if (TextUtils.equals(uid, this.LIZIZ) && (c10v6 = this.LIZLLL) != null) {
            c10v6.LIZ(this.LJ, this.LJFF);
        }
        this.LJI.invoke(Boolean.TRUE, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C10V3(User user, C10V6 c10v6, int i, Integer num, Function2<? super Boolean, ? super String, Unit> function2, C10V5 c10v5) {
        String uid;
        this.LIZJ = user;
        this.LIZLLL = c10v6;
        this.LJ = i;
        this.LJFF = num;
        this.LJI = function2;
        this.LJII = c10v5;
        if (user != null) {
            uid = user.getUid();
        } else {
            uid = null;
        }
        this.LIZIZ = uid;
    }
}
