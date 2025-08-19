package X;

import android.content.Context;
import android.text.SpannableString;
import android.view.View;
import com.bytedance.android.live.base.model.data.activityemoji.IActivityEmoji;
import com.bytedance.android.live.core.widget.GradientEditText;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livehostapi.business.model.emoji.BaseEmoji;
import com.bytedance.android.livehostapi.foundation.IHostContext;
import com.bytedance.android.livesdk.interactivity.api.IExpressionService;
import com.bytedance.android.livesdk.interactivity.api.emoji.FusionEmoji;
import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0rCM, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1583430rCM implements InterfaceC1584750rEU, C07VH {
    @Override // X.C07VH
    public final void onStart() {
    }

    @Override // X.C07VH
    public final void onStop() {
    }

    @Override // X.InterfaceC1584750rEU
    public final List<Object> LIZJ(CharSequence charSequence) {
        return C1585130rF6.LJ(charSequence);
    }

    @Override // X.InterfaceC1584750rEU
    public final SpannableString LIZIZ(CharSequence charSequence, float f) {
        return C1585130rF6.LJI(charSequence, f);
    }

    @Override // X.InterfaceC1584750rEU
    public final GradientEditText LIZ(int i, Context context) {
        return ((IExpressionService) ServiceManager.LJIIJ(IExpressionService.class)).createEmojiEditText(context, i);
    }

    @Override // X.InterfaceC1584750rEU
    public final View LIZLLL(boolean z, boolean z2, final Function2 onEmojiSelected, final Function0 onEmojiDeleted, final Function0 dismissDialog) {
        Context context;
        boolean z3 = z2;
        Intrinsics.checkNotNullParameter(onEmojiSelected, "onEmojiSelected");
        Intrinsics.checkNotNullParameter(onEmojiDeleted, "onEmojiDeleted");
        Intrinsics.checkNotNullParameter(dismissDialog, "dismissDialog");
        if (ServiceManager.getService(IHostContext.class) == null || (context = ((IHostContext) ServiceManager.LJIIJ(IHostContext.class)).context()) == null) {
            return null;
        }
        if (z) {
            z3 = false;
        }
        return ((IExpressionService) ServiceManager.LJIIJ(IExpressionService.class)).createExpressionPanelV3(context, new C1583980rDF(z3, false, false, false, new InterfaceC1581650r9U() { // from class: X.0rCN
            @Override // X.InterfaceC1581650r9U
            public final void LIZJ(String str, String str2) {
            }

            @Override // X.InterfaceC1581650r9U
            public final /* synthetic */ void LIZLLL(IActivityEmoji iActivityEmoji) {
            }

            @Override // X.InterfaceC1581650r9U
            public final Object LJ() {
                return null;
            }

            @Override // X.InterfaceC1581650r9U
            public final /* synthetic */ void LJFF(FusionEmoji fusionEmoji) {
            }

            @Override // X.InterfaceC1581650r9U
            public final /* synthetic */ void LJI(String str) {
            }

            @Override // X.InterfaceC1581650r9U
            public final void sendMsg() {
            }

            @Override // X.InterfaceC1581650r9U
            public final void LIZ() {
                onEmojiDeleted.invoke();
            }

            @Override // X.InterfaceC1581650r9U
            public final void dismissDialog() {
                dismissDialog.invoke();
            }

            @Override // X.InterfaceC1581650r9U
            public final void LIZIZ(BaseEmoji baseEmoji, String str) {
                onEmojiSelected.invoke(baseEmoji, str);
            }
        }));
    }
}
