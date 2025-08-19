package X;

import android.graphics.Rect;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.videoshop.api.AttachListener;
import com.ss.android.videoshop.mediaview.SimpleMediaView;

/* renamed from: X.19Pn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public class C21576819Pn implements AttachListener {
    @Override // com.ss.android.videoshop.api.AttachListener
    public final void attachCurrent(SimpleMediaView simpleMediaView) {
    }

    @Override // com.ss.android.videoshop.api.AttachListener
    public final void detachCurrent(SimpleMediaView simpleMediaView) {
        if (!simpleMediaView.isReleased()) {
            C21600619Yr.LIZIZ(simpleMediaView.getPlayEntity(), "scroll_out");
            simpleMediaView.release();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("detachCurrent release simpleMediaView:");
            sb.append(hashCode());
            StringBuilderCache.release(sb);
        }
    }

    @Override // com.ss.android.videoshop.api.AttachListener
    public void onScrollVisibilityChange(SimpleMediaView simpleMediaView, boolean z) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onScrollVisibilityChange visible:");
        sb.append(z);
        sb.append(" simpleMediaView:");
        sb.append(hashCode());
        StringBuilderCache.release(sb);
        if (!z && !simpleMediaView.isReleased()) {
            Rect rect = new Rect();
            simpleMediaView.getGlobalVisibleRect(rect);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("onScrollVisibilityChange release simpleMediaView show:");
            sb2.append(simpleMediaView.isShown());
            sb2.append(" globalrect:");
            sb2.append(rect.toShortString());
            StringBuilderCache.release(sb2);
            C21600619Yr.LIZIZ(simpleMediaView.getPlayEntity(), "scroll_out");
            simpleMediaView.release();
        }
    }
}
