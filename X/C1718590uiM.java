package X;

import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.UIUtils;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.arch.widgets.base.NextLiveData;
import com.ss.android.ugc.aweme.im.business.chat.feature.input.panel.KeyboardHelper;
import com.ss.android.ugc.aweme.im.business.chat.feature.input.panel.SoftInputResizeFuncLayoutView;
import com.ss.android.ugc.aweme.im.consult.IMConsultViewModel;
import com.ss.android.ugc.aweme.im.consult.chat.IMConsultSessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.model.TextContent;
import com.ss.android.ugc.aweme.im.sdk.group.GroupMemberManager;
import java.util.HashMap;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS311S0000000_14;
import kotlin.jvm.internal.ALambdaS111S0400000_34;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0uiM, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1718590uiM extends AbstractViewOnAttachStateChangeListenerC1718710uiY<C1734720v8N> implements InterfaceC1734730v8O {
    public final SessionInfo c;
    public RecyclerView d;
    public C1798706uM e;
    public final Lazy f;

    @Override // X.AbstractViewOnAttachStateChangeListenerC1718710uiY
    public final int LJIIL() {
        return R.layout.__res_0x7f0d1ac1;
    }

    @Override // X.InterfaceC1734730v8O
    public final int LIZ() {
        int keyboardHeight = KeyboardHelper.Companion.getKeyboardHeight();
        int screenHeight = UIUtils.getScreenHeight(C1740710vI2.LIZJ());
        if (keyboardHeight > 0) {
            double d = keyboardHeight;
            double d2 = screenHeight;
            if (d <= 0.6d * d2 && d >= d2 * 0.4d) {
                return keyboardHeight;
            }
        }
        return ((Number) this.f.getValue()).intValue();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v9, types: [X.0uVL] */
    public C1718590uiM(Fragment fragment, SoftInputResizeFuncLayoutView container, SessionInfo sessionInfo) {
        final IMConsultSessionInfo iMConsultSessionInfo;
        NextLiveData<C1712990uZK> nextLiveDataYk1;
        C1712990uZK value;
        List<C1798806uN> listLIZ;
        super(container);
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(container, "container");
        Intrinsics.checkNotNullParameter(sessionInfo, "sessionInfo");
        this.c = sessionInfo;
        C1798706uM c1798706uM = null;
        if (sessionInfo instanceof IMConsultSessionInfo) {
            iMConsultSessionInfo = (IMConsultSessionInfo) sessionInfo;
        } else {
            iMConsultSessionInfo = null;
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.b, R.id.wl__res_0x7f0a940c);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        RecyclerView recyclerView = (RecyclerView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        this.d = recyclerView;
        if (recyclerView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("recyclerView");
            recyclerView = null;
        }
        RecyclerView recyclerView2 = this.d;
        if (recyclerView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("recyclerView");
            recyclerView2 = null;
        }
        recyclerView.setLayoutManager(new LinearLayoutManager(recyclerView2.getContext()));
        C1798706uM c1798706uM2 = new C1798706uM(new C06U7() { // from class: X.0uVL
            @Override // X.C06U7
            public final void LIZ(C1798806uN answer) {
                Intrinsics.checkNotNullParameter(answer, "answer");
                C1718590uiM c1718590uiM = this.LIZ;
                c1718590uiM.getClass();
                TextContent textContentObtain = TextContent.obtain(answer.LIZ(), 709);
                C532230KnK.LIZIZ(textContentObtain, c1718590uiM.c.getConversationId());
                C1743650vMm c1743650vMmLIZIZ = C1743660vMn.LIZIZ(null);
                HashMap map = new HashMap();
                map.put("a:item_label", answer.LIZIZ());
                map.put("a:s_sender_role", String.valueOf(C1858710yMM.LIZIZ));
                GroupMemberManager groupMemberManager = GroupMemberManager.LIZ;
                String conversationId = c1718590uiM.c.getConversationId();
                long jLIZLLL = C568800MCl.LIZLLL();
                C568800MCl.LIZJ();
                GroupMemberManager.LJIIIIZZ(jLIZLLL, new ALambdaS111S0400000_34((InterfaceC580460Miv) c1743650vMmLIZIZ, (InterfaceC580460Miv) c1718590uiM, (C1718590uiM) textContentObtain, (TextContent) map, (HashMap<String, String>) 7), conversationId, "getConsultStaffName");
                IMConsultSessionInfo iMConsultSessionInfo2 = iMConsultSessionInfo;
                if (iMConsultSessionInfo2 != null) {
                    C1713430ua2.LIZ("freq_reply", iMConsultSessionInfo2);
                }
            }
        });
        this.e = c1798706uM2;
        IMConsultViewModel iMConsultViewModelLIZJ = C1713430ua2.LIZJ(fragment);
        if (iMConsultViewModelLIZJ != null && (nextLiveDataYk1 = iMConsultViewModelLIZJ.Yk1()) != null && (value = nextLiveDataYk1.getValue()) != null && (listLIZ = value.LIZ()) != null) {
            ((List) c1798706uM2.b.getValue()).clear();
            ((List) c1798706uM2.b.getValue()).addAll(listLIZ);
            c1798706uM2.notifyDataSetChanged();
        }
        RecyclerView recyclerView3 = this.d;
        if (recyclerView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("recyclerView");
            recyclerView3 = null;
        }
        C1798706uM c1798706uM3 = this.e;
        if (c1798706uM3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adapter");
        } else {
            c1798706uM = c1798706uM3;
        }
        recyclerView3.setAdapter(c1798706uM);
        this.f = LazyKt__LazyJVMKt.lazy(AFLambdaS311S0000000_14.get$arr$(606));
    }
}
