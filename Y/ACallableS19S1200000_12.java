package Y;

import X.C0IF4;
import X.C0KF8;
import X.C1898770zOy;
import X.C540660L2f;
import X.C559630LqQ;
import X.C580980Mjl;
import android.content.Context;
import android.graphics.Bitmap;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.im.core.model.Message;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.familiar.presenter.AvatarStoryPublishClickPresenter;
import com.ss.android.ugc.aweme.im.sdk.chat.media.EncryptUrlModel;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.aweme.social.util.ImageBitmapUtils;
import java.io.File;
import java.util.concurrent.Callable;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.jvm.internal.ALambdaS843S0100000_12;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* loaded from: classes5.dex */
public class ACallableS19S1200000_12 implements Callable {
    public final int $t;
    public Object l1;
    public Object l2;
    public String s0;

    @Override // java.util.concurrent.Callable
    public final Object call() {
        switch (this.$t) {
            case 0:
                return call$0(this);
            case 1:
                return call$1(this);
            case 2:
                return call$2(this);
            case 3:
                return call$3(this);
            case 4:
                return call$4(this);
            default:
                return null;
        }
    }

    public static final Object call$0(ACallableS19S1200000_12 aCallableS19S1200000_12) {
        C0KF8 c0kf8 = (C0KF8) aCallableS19S1200000_12.l1;
        Context context = (Context) aCallableS19S1200000_12.l2;
        c0kf8.LIZIZ(context, true, aCallableS19S1200000_12.s0, new ALambdaS843S0100000_12(context, 152));
        return Unit.INSTANCE;
    }

    public static final Object call$1(ACallableS19S1200000_12 aCallableS19S1200000_12) {
        AvatarStoryPublishClickPresenter avatarStoryPublishClickPresenter = new AvatarStoryPublishClickPresenter("profile_photo");
        FragmentActivity fragmentActivity = (FragmentActivity) aCallableS19S1200000_12.l1;
        String str = aCallableS19S1200000_12.s0;
        Bitmap bitmap = (Bitmap) aCallableS19S1200000_12.l2;
        Intrinsics.checkNotNull(bitmap);
        avatarStoryPublishClickPresenter.LIZIZ(fragmentActivity, str, bitmap, false);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v3, types: [T, android.graphics.Bitmap] */
    public static final Object call$2(ACallableS19S1200000_12 aCallableS19S1200000_12) {
        Ref.ObjectRef objectRef = (Ref.ObjectRef) aCallableS19S1200000_12.l1;
        Lazy lazy = ImageBitmapUtils.LIZ;
        objectRef.element = ImageBitmapUtils.LIZ((Bitmap) aCallableS19S1200000_12.l2, null);
        C540660L2f.LJII(60, Bitmap.CompressFormat.PNG, (Bitmap) ((Ref.ObjectRef) aCallableS19S1200000_12.l1).element, new File(aCallableS19S1200000_12.s0));
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v3, types: [T, android.graphics.Bitmap] */
    public static final Object call$3(ACallableS19S1200000_12 aCallableS19S1200000_12) {
        Ref.ObjectRef objectRef = (Ref.ObjectRef) aCallableS19S1200000_12.l1;
        Lazy lazy = ImageBitmapUtils.LIZ;
        objectRef.element = ImageBitmapUtils.LIZ((Bitmap) aCallableS19S1200000_12.l2, null);
        C540660L2f.LJII(60, Bitmap.CompressFormat.PNG, (Bitmap) ((Ref.ObjectRef) aCallableS19S1200000_12.l1).element, C1898770zOy.LIZ(aCallableS19S1200000_12.s0, true));
        return null;
    }

    public static final Object call$4(ACallableS19S1200000_12 aCallableS19S1200000_12) {
        try {
            UrlModel urlModel = (UrlModel) aCallableS19S1200000_12.l1;
            if (urlModel instanceof EncryptUrlModel) {
                String md5 = ((EncryptUrlModel) urlModel).getMd5();
                IMModuleTag iMModuleTag = IMModuleTag.IM_MEDIA;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("checkImageUpload md5  ");
                sb.append(md5);
                IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
                String strLIZJ = C0IF4.LIZJ(new File(aCallableS19S1200000_12.s0));
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("checkImageUpload fileMD5  ");
                sb2.append(strLIZJ);
                IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb2), null);
                C580980Mjl.LIZIZ((Message) aCallableS19S1200000_12.l2, md5, strLIZJ, ((EncryptUrlModel) ((UrlModel) aCallableS19S1200000_12.l1)).getOid());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.bu.mediaselectpage.sender.upl.UploadCheck$checkImageUpload$1", "cal", "java/lang/Exception", ProfileManager.VERSION);
            C559630LqQ.LJFF(e.toString(), false, false, false, 14);
        }
        return Unit.INSTANCE;
    }

    public ACallableS19S1200000_12(Object obj, String str, Object obj2, int i) {
        this.$t = i;
        this.l1 = obj2;
        this.l2 = obj;
        this.s0 = str;
    }
}
