package X;

import Y.ACallableS51S0101000_13;
import android.graphics.Bitmap;
import android.graphics.drawable.Animatable;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LifecycleOwnerKt;
import com.bytedance.im.core.model.Conversation;
import com.facebook.drawee.controller.BaseControllerListener;
import com.facebook.imagepipeline.image.ImageInfo;
import com.facebook.imagepipeline.request.ImageRequest;
import com.ss.android.ugc.aweme.im.business.wallpapersettingpage.ChatWallpaperHelper;
import com.ss.android.ugc.aweme.im.format.chatroom.FormatChatRoomRootUI;
import com.ss.android.ugc.aweme.im.format.chatroom.FormatChatRoomRootUI$initObserver$4$1$1$3$onFinalImageSet$1;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.aweme.im.thread.ImTask;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.Job;

/* renamed from: X.0Lmy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C557490Lmy extends BaseControllerListener<ImageInfo> {
    public final /* synthetic */ Ref.ObjectRef<Job> LIZ;
    public final /* synthetic */ FormatChatRoomRootUI LIZIZ;
    public final /* synthetic */ Ref.BooleanRef LIZJ;
    public final /* synthetic */ Ref.ObjectRef<Bitmap> LIZLLL;
    public final /* synthetic */ C553500LgX LJ;
    public final /* synthetic */ ChatWallpaperHelper LJFF;

    @Override // com.facebook.drawee.controller.BaseControllerListener
    public final void onFailure(String str, ImageRequest imageRequest, Throwable th) {
        String conversationId = null;
        IMLog2.LJIIJ(IMModuleTag.CHAT_THEME, "load fresco fail", null);
        super.onFailure(str, imageRequest, th);
        Conversation conversation = this.LIZIZ.getConversation();
        if (conversation != null) {
            conversationId = conversation.getConversationId();
        }
        C552350Leg.LIZJ(5, conversationId);
        C557600Ln9.LJI = Long.valueOf(System.currentTimeMillis());
        Conversation conversation2 = this.LIZIZ.getConversation();
        if (conversation2 != null) {
            ImTask.callInBackground("LoadMobReporter_report", new ACallableS51S0101000_13(conversation2, 2, 0));
        }
        this.LIZIZ.dispatchThemeChanged(false, this.LIZJ.element);
    }

    /* JADX WARN: Type inference failed for: r0v9, types: [T, kotlinx.coroutines.Job] */
    @Override // com.facebook.drawee.controller.BaseControllerListener, com.facebook.drawee.controller.ControllerListener
    public final void onFinalImageSet(String str, Object obj, Animatable animatable) {
        ImageInfo imageInfo = (ImageInfo) obj;
        C557600Ln9.LJII = Long.valueOf(System.currentTimeMillis());
        IMLog2.LJIIJ(IMModuleTag.CHAT_THEME, "load fresco succeess", null);
        super.onFinalImageSet(str, imageInfo, animatable);
        C557600Ln9.LJFF = Long.valueOf(System.currentTimeMillis());
        this.LIZ.element = BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope((LifecycleOwner) this.LIZIZ.getInjectionAware().get(LifecycleOwner.class, null)), null, null, new FormatChatRoomRootUI$initObserver$4$1$1$3$onFinalImageSet$1(this.LIZJ, this, str, imageInfo, animatable, this.LIZIZ, this.LIZLLL, this.LJ, this.LJFF, null), 3, null);
    }

    public C557490Lmy(Ref.ObjectRef<Job> objectRef, FormatChatRoomRootUI formatChatRoomRootUI, Ref.BooleanRef booleanRef, Ref.ObjectRef<Bitmap> objectRef2, C553500LgX c553500LgX, ChatWallpaperHelper chatWallpaperHelper) {
        this.LIZ = objectRef;
        this.LIZIZ = formatChatRoomRootUI;
        this.LIZJ = booleanRef;
        this.LIZLLL = objectRef2;
        this.LJ = c553500LgX;
        this.LJFF = chatWallpaperHelper;
    }
}
