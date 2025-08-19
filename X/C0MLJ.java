package X;

import android.graphics.drawable.Animatable;
import android.net.Uri;
import android.view.View;
import com.bytedance.im.core.model.Message;
import com.bytedance.lighten.core.ImageInfo;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.story.StoryVideoViewHolder;

/* renamed from: X.0MLJ, reason: invalid class name */
/* loaded from: classes6.dex */
public final class C0MLJ implements InterfaceC1893170zFw {
    public final /* synthetic */ StoryVideoViewHolder LIZIZ;
    public final /* synthetic */ Message LIZJ;

    @Override // X.InterfaceC1893170zFw, com.bytedance.lighten.core.listener.ImageDisplayListener
    public final void onFailed(Uri uri, View view, Throwable th) {
    }

    @Override // X.InterfaceC1893170zFw, com.bytedance.lighten.core.listener.ImageDisplayListener
    public final void onIntermediateImageFailed(Uri uri, Throwable th) {
    }

    @Override // X.InterfaceC1893170zFw, com.bytedance.lighten.core.listener.ImageDisplayListener
    public final void onIntermediateImageSet(Uri uri, ImageInfo imageInfo) {
    }

    @Override // X.InterfaceC1893170zFw, com.bytedance.lighten.core.listener.ImageDisplayListener
    public final void onRelease(Uri uri) {
    }

    @Override // X.InterfaceC1893170zFw, com.bytedance.lighten.core.listener.ImageDisplayListener
    public final void onStart(Uri uri, View view) {
    }

    public C0MLJ(StoryVideoViewHolder storyVideoViewHolder, Message message) {
        this.LIZIZ = storyVideoViewHolder;
        this.LIZJ = message;
    }

    @Override // X.InterfaceC1893170zFw, com.bytedance.lighten.core.listener.ImageDisplayListener
    public final void onComplete(Uri uri, View view, ImageInfo imageInfo, Animatable animatable) {
        View view2 = this.LIZIZ.itemView;
        String uuid = this.LIZJ.getUuid();
        if (uuid == null) {
            uuid = "";
        }
        view2.setTag(uuid);
    }
}
