package X;

import com.bytedance.im.core.model.IMError;
import com.bytedance.im.core.proto.SpeakPermissionMode;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* renamed from: X.0FeV, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C399360FeV extends AbstractC1834280xix<Boolean> {
    public final /* synthetic */ SpeakPermissionMode b;
    public final /* synthetic */ Function0<Unit> c;
    public final /* synthetic */ Function1<IMError, Unit> d;

    @Override // X.AbstractC1834280xix
    public final C1834290xiy LIZ() {
        return new C1834290xiy("v1/conversation/block_conversation", System.currentTimeMillis(), "set_speak_permission_mode", "GroupSpeakPermissionManageViewModel", MapsKt__MapsJVMKt.mapOf(TuplesKt.to("to_mode", this.b.name())));
    }

    @Override // X.AbstractC1834280xix, com.bytedance.im.core.client.callback.IRequestListener
    public final void onFailure(IMError iMError) {
        super.onFailure(iMError);
        IMModuleTag iMModuleTag = IMModuleTag.SPEAK_PERMISSION;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("GroupSpeakPermissionManageViewModel.setConversationSpeakPermissionMode failed: [conversationId=");
        sb.append(this.a);
        sb.append(", mode=");
        sb.append(this.b);
        sb.append(", error=");
        sb.append(iMError);
        sb.append(']');
        IMLog2.LIZJ(iMModuleTag, StringBuilderCache.release(sb));
        Function1<IMError, Unit> function1 = this.d;
        if (function1 != null) {
            function1.invoke(iMError);
        }
    }

    @Override // X.AbstractC1834280xix, com.bytedance.im.core.client.callback.IRequestListener
    public final void onSuccess(Object obj) {
        super.onSuccess(obj);
        IMModuleTag iMModuleTag = IMModuleTag.SPEAK_PERMISSION;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("GroupSpeakPermissionManageViewModel.setConversationSpeakPermissionMode success: [conversationId=");
        sb.append(this.a);
        sb.append(", mode=");
        sb.append(this.b);
        sb.append(']');
        IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
        Function0<Unit> function0 = this.c;
        if (function0 != null) {
            function0.invoke();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public C399360FeV(SpeakPermissionMode speakPermissionMode, Function0<Unit> function0, Function1<? super IMError, Unit> function1, String str) {
        super(str);
        this.b = speakPermissionMode;
        this.c = function0;
        this.d = function1;
    }
}
