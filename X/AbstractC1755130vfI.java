package X;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.UpdateConversationInfo;
import com.bytedance.memoryx.StringBuilderCache;
import com.common.utils.UExKt;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.aweme.im.zoom.ZoomUtils;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0vfI, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public abstract class AbstractC1755130vfI<T> extends AbstractC1832320xfn<T> implements InterfaceC1755150vfK {
    public final C0FQ7 s;

    /* renamed from: t, reason: collision with root package name */
    public String f3733t;
    public boolean u;

    public void LJJIIJZLJL() {
    }

    public abstract void LJJIIZI();

    public abstract int LJJIJIIJIL();

    @Override // X.AbstractC1832320xfn, com.ss.android.ugc.aweme.im.sdk.chatprofile.block.core.Block, androidx.lifecycle.LifecycleEventObserver
    public void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    public void LJJIIZ() {
        LJJII();
    }

    public final Conversation LJJIJIIJI() {
        return C1723450uqC.LIZ().LJII(this.f3733t);
    }

    public final void LJJIJ() {
        IMModuleTag iMModuleTag = IMModuleTag.GROUP_SETTING;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("blockName = ");
        sb.append(getClass().getSimpleName());
        sb.append(", compatHalfLiveMuteState, isHalf = ");
        sb.append(this.u);
        IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
        if (this.u) {
            PlatformAbility.LIZIZ.getLive().LIZJ();
        }
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chatprofile.block.core.Block
    public void LJIIJJI() {
        boolean zBooleanValue;
        Object obj = LJIILLIIL().LIZ.get("conversation_id");
        Object obj2 = null;
        if (obj == null || !(obj instanceof String)) {
            obj = null;
        }
        String str = (String) obj;
        if (str == null) {
            str = "";
        }
        this.f3733t = str;
        Object obj3 = LJIILLIIL().LIZ.get("half_live");
        if (obj3 != null && (obj3 instanceof Boolean)) {
            obj2 = obj3;
        }
        Boolean bool = (Boolean) obj2;
        if (bool != null) {
            zBooleanValue = bool.booleanValue();
        } else {
            zBooleanValue = false;
        }
        this.u = zBooleanValue;
        LJJIIJ(0);
        LJJIIZI();
        LJJIIJZLJL();
        LJJIIZ();
    }

    public void LJII(Conversation conversation) {
        Intrinsics.checkNotNullParameter(conversation, "conversation");
    }

    public AbstractC1755130vfI(C0FQ7 itemData) {
        Intrinsics.checkNotNullParameter(itemData, "itemData");
        this.s = itemData;
        this.f3733t = "";
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.aweme.im.sdk.chatprofile.block.core.Block
    public final T LJJIIJ(int i) {
        if (this.g == i) {
            return this;
        }
        super.LJJIIJ(i);
        return this;
    }

    public final int LJJIJIL(int i) {
        float f;
        Context context = LJIILJJIL().getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        List<Integer> list = ZoomUtils.LIZ;
        C1846730y32 c1846730y32LJIIJJI = PlatformAbility.LIZIZ.getFont().LJIIJJI(context);
        if (c1846730y32LJIIJJI != null) {
            f = c1846730y32LJIIJJI.LIZIZ;
        } else {
            f = 1.0f;
        }
        return (int) UExKt.LIZ(i * f);
    }

    @Override // X.InterfaceC1755150vfK
    public void LIZLLL(Conversation conversation, UpdateConversationInfo updateConversationInfo) {
        C1755140vfJ.LIZ(this, conversation, updateConversationInfo);
    }

    public void onUpdateConversation(Conversation conversation, int i) {
        Intrinsics.checkNotNullParameter(conversation, "conversation");
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chatprofile.block.core.Block
    public View LJIIZILJ(Context context, ViewGroup.MarginLayoutParams layoutConfig) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(layoutConfig, "layoutConfig");
        View viewInflate = LayoutInflater.from(context).inflate(LJJIJIIJIL(), (ViewGroup) null);
        Intrinsics.checkNotNullExpressionValue(viewInflate, "inflate(...)");
        return viewInflate;
    }
}
