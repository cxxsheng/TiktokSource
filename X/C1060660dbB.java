package X;

import android.content.Context;
import android.graphics.Rect;
import com.bytedance.common.profilesdk.ProfileManager;
import com.ss.android.ugc.aweme.comment.model.Comment;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import org.json.JSONException;

/* renamed from: X.0dbB, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1060660dbB extends AbstractC1041720d6d<C0YVN> {
    public final C1069200dox a;
    public final WeakReference<InterfaceC1069260dp3> b;

    @Override // X.AbstractC1041720d6d
    public final void LJJIIJ() {
        this.a.LJIL();
    }

    @Override // X.AbstractC1041720d6d
    public final Comment i2() {
        return this.a.getData();
    }

    @Override // X.AbstractC1041720d6d
    public final void j2() throws JSONException {
        C1069200dox c1069200dox = this.a;
        if (c1069200dox != null) {
            c1069200dox.LJIIZILJ();
        }
    }

    public final void k2(C0YVN c0yvn) {
        this.a.setData(c0yvn);
        if (C1544500qBZ.LIZIZ != null) {
            HashMap map = new HashMap();
            AwemeRawAd awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(c0yvn.LIZ);
            if (awemeRawAdLIZIZ != null) {
                map.put("is_ads", ProfileManager.VERSION);
                map.put("cid", awemeRawAdLIZIZ.getCreativeIdStr());
                map.put("log_extra", awemeRawAdLIZIZ.getLogExtra());
            } else {
                map.put("is_ads", "0");
            }
            Aweme aweme = c0yvn.LIZ;
            if (aweme != null) {
                map.put("aid", aweme.getAid());
            }
            C1544500qBZ.LIZIZ.onEventV3Map("ad_comment_vh_bind", map);
        }
        Rect rect = c0yvn.LIZJ;
        C1069200dox c1069200dox = this.a;
        if (rect != null) {
            int paddingTop = rect.top;
            if (paddingTop < 0) {
                paddingTop = c1069200dox.getPaddingTop();
            }
            int paddingBottom = rect.bottom;
            if (paddingBottom < 0) {
                paddingBottom = c1069200dox.getPaddingBottom();
            }
            int paddingStart = rect.left;
            if (paddingStart < 0) {
                paddingStart = c1069200dox.getPaddingStart();
            }
            int paddingEnd = rect.right;
            if (paddingEnd < 0) {
                paddingEnd = c1069200dox.getPaddingEnd();
            }
            c1069200dox.setPaddingRelative(paddingStart, paddingTop, paddingEnd, paddingBottom);
        }
        if (this.b.get() != null) {
            this.a.setOnInternalEventListener(this.b.get());
        }
    }

    @Override // X.AbstractC1041720d6d
    public final /* bridge */ /* synthetic */ void h2(Context context, C0YVN c0yvn) {
        k2(c0yvn);
    }

    public C1060660dbB(C1069200dox c1069200dox, InterfaceC1069260dp3 interfaceC1069260dp3) {
        super(c1069200dox);
        this.a = c1069200dox;
        this.b = new WeakReference<>(interfaceC1069260dp3);
    }
}
