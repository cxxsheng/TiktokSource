package X;

import android.content.Context;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.router.OpenExceptionCallback;
import com.bytedance.router.SmartRoute;
import com.bytedance.router.SmartRouter;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.sdk.chatprofile.block.base.CommonSettingTextBlock;
import com.ss.android.ugc.aweme.im.sdk.chatprofile.model.RefreshFrom;
import com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;

/* renamed from: X.0xfz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1832440xfz extends CommonSettingTextBlock<C1832440xfz> {
    @Override // com.ss.android.ugc.aweme.im.sdk.chatprofile.block.base.CommonSettingTextBlock, X.AbstractC1755130vfI, X.AbstractC1832320xfn, com.ss.android.ugc.aweme.im.sdk.chatprofile.block.core.Block, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // X.AbstractC1832320xfn, com.ss.android.ugc.aweme.im.sdk.chatprofile.block.core.Block
    public final void onCreate() {
        super.onCreate();
        EventBusWrapper.register(this);
    }

    @Override // X.AbstractC1832320xfn, com.ss.android.ugc.aweme.im.sdk.chatprofile.block.core.Block
    public final void onDestroy() {
        super.onDestroy();
        EventBusWrapper.unregister(this);
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chatprofile.block.base.CommonSettingTextBlock, X.AbstractC1755130vfI
    public final void LJJIIZI() {
        super.LJJIIZI();
        LJJJ(null);
        DuxTextView duxTextViewLJJIL = LJJIL();
        if (duxTextViewLJJIL != null) {
            ViewExtensionsKt.LJIIIIZZ(duxTextViewLJJIL);
        }
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chatprofile.block.base.CommonSettingTextBlock
    public final void LJJIZ() {
        Context context;
        C394640FSp c394640FSp = this.d;
        if (c394640FSp != null && (context = c394640FSp.LIZ) != null) {
            SmartRoute smartRouteBuildRoute = SmartRouter.buildRoute(context, "aweme://im/FansGroup/MasterState");
            smartRouteBuildRoute.withParam("enter_from", "chat_setting");
            smartRouteBuildRoute.withParam("conversation_id_from", this.f3733t);
            smartRouteBuildRoute.withTempOpenExceptionCallback(new OpenExceptionCallback() { // from class: X.0xg0
                @Override // com.bytedance.router.OpenExceptionCallback
                public final void onFailWithException(String str, String str2, Exception exc) {
                    IMModuleTag iMModuleTag = IMModuleTag.GROUP_SETTING;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("open SelfFansGroupActivity failed: [url=");
                    sb.append(str);
                    sb.append(", error=");
                    sb.append(str2);
                    sb.append(']');
                    IMLog2.LIZJ(iMModuleTag, StringBuilderCache.release(sb));
                }
            });
            smartRouteBuildRoute.open();
            C1854550yFe.LIZJ(this.f3733t, null, ConversationExtKt.LJJJJ(LJJIJIIJI()), "chat_setting", "redirect");
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1832440xfz(C0FQ7 data) {
        super(data);
        Intrinsics.checkNotNullParameter(data, "data");
    }

    public final void LJJJ(Boolean bool) {
        DuxTextView duxTextViewLJJIL = LJJIL();
        if (duxTextViewLJJIL != null) {
            boolean zAreEqual = Intrinsics.areEqual(bool, Boolean.TRUE);
            int i = R.string.__res_0x7f114ac9;
            if (!zAreEqual && (Intrinsics.areEqual(bool, Boolean.FALSE) || !ConversationExtKt.LLJLL(LJJIJIIJI()))) {
                i = R.string.__res_0x7f114aca;
            }
            duxTextViewLJJIL.setText(i);
        }
    }

    @Subscribe
    public final void onEvent(C1830460xcn event) {
        Object obj;
        Intrinsics.checkNotNullParameter(event, "event");
        if (Intrinsics.areEqual(event.LIZ, RefreshFrom.MY_GROUP_LIST_SHOW_CHANGE.getValue())) {
            Map<String, Object> map = event.LIZJ;
            Boolean boolValueOf = null;
            if (map != null && (obj = map.get("show_group_list")) != null) {
                if (!(obj instanceof List)) {
                    obj = null;
                }
                List list = (List) obj;
                if (list != null) {
                    boolValueOf = Boolean.valueOf(list.contains(this.f3733t));
                }
            }
            LJJJ(boolValueOf);
        }
    }

    @Override // X.AbstractC1755130vfI, X.InterfaceC1755150vfK
    public final void onUpdateConversation(Conversation conversation, int i) {
        Intrinsics.checkNotNullParameter(conversation, "conversation");
        if (i != 5 && i != 21) {
            return;
        }
        LJJJ(null);
    }
}
