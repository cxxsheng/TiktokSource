package X;

import android.os.Bundle;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.im.core.client.callback.IRequestListener;
import com.bytedance.im.core.model.IMError;
import com.bytedance.im.core.model.Message;
import com.bytedance.memoryx.StringBuilderCache;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.im.abtest.IMVideoPlayCacheOnCardClick;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.bullet.ImEnterMediaDetailAction;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.ImBulletViewContent;
import com.ss.android.ugc.aweme.im.sdk.chat.utils.ShootTogetherHelper;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import java.util.List;
import kotlin.jvm.internal.Ref;

/* renamed from: X.0Ma1, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C574940Ma1 implements IRequestListener<List<? extends Message>> {
    public final /* synthetic */ ImEnterMediaDetailAction a;
    public final /* synthetic */ Ref.ObjectRef<Boolean> b;
    public final /* synthetic */ FragmentActivity c;
    public final /* synthetic */ SessionInfo d;
    public final /* synthetic */ boolean e;
    public final /* synthetic */ Bundle f;

    @Override // com.bytedance.im.core.client.callback.IRequestListener
    public final void onFailure(IMError iMError) {
        String string;
        if (iMError == null || (string = iMError.toString()) == null) {
            string = "";
        }
        C559630LqQ.LJFF(string, false, false, false, 14);
    }

    @Override // com.bytedance.im.core.client.callback.IRequestListener
    public final void onSuccess(List<? extends Message> list) {
        String strValueOf;
        ImBulletViewContent imBulletViewContent;
        List<? extends Message> list2 = list;
        if (list2 != null && !list2.isEmpty()) {
            Message message = list2.get(0);
            if (message.getMsgType() == 141 || message.getMsgType() == 153) {
                ShootTogetherHelper shootTogetherHelper = ShootTogetherHelper.LIZ;
                if (ShootTogetherHelper.LJIIIZ(true)) {
                    return;
                }
            }
            if (message.getMsgType() == 110) {
                BaseContent baseContentLIZ = C576640Mcl.LIZ(message);
                if ((baseContentLIZ instanceof ImBulletViewContent) && (imBulletViewContent = (ImBulletViewContent) baseContentLIZ) != null) {
                    strValueOf = imBulletViewContent.getItemId();
                } else {
                    IMLog.LIZJ("content=null");
                    this.a.logVideoPlayFailed(this.b.element, "content=null", message);
                    return;
                }
            } else {
                strValueOf = String.valueOf(message.getMsgId());
            }
            if (strValueOf != null && strValueOf.length() != 0) {
                if (IMVideoPlayCacheOnCardClick.LIZ()) {
                    PlatformAbility.LIZIZ.getCommonFeed().LJIJJLI(message, "click_ImEnterMediaDetailAction");
                }
                this.a.goToDetailFeed(this.c, message, strValueOf, this.d, !this.e, this.f, this.b.element);
                return;
            } else {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("itemId=");
                sb.append(strValueOf);
                IMLog.LIZJ(StringBuilderCache.release(sb));
                this.a.logVideoPlayFailed(this.b.element, "itemId=null", message);
                return;
            }
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("result=");
        sb2.append(list2);
        IMLog.LIZJ(StringBuilderCache.release(sb2));
    }

    public C574940Ma1(ImEnterMediaDetailAction imEnterMediaDetailAction, Ref.ObjectRef<Boolean> objectRef, FragmentActivity fragmentActivity, SessionInfo sessionInfo, boolean z, Bundle bundle) {
        this.a = imEnterMediaDetailAction;
        this.b = objectRef;
        this.c = fragmentActivity;
        this.d = sessionInfo;
        this.e = z;
        this.f = bundle;
    }
}
