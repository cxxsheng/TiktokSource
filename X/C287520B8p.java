package X;

import Y.ACListenerS19S0200000_6;
import android.content.Context;
import android.text.SpannableString;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.UIUtils;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.choosemusic.model.SearchSugEntity;
import com.ss.android.ugc.aweme.discover.model.Position;
import com.ss.android.ugc.aweme.music.uipack.view.SugCompletionView;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0B8p, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C287520B8p extends RecyclerView.ViewHolder {
    public final TextView a;
    public final ViewGroup b;
    public SearchSugEntity c;

    public final void h2(SearchSugEntity entity) {
        SpannableString spannableString;
        Intrinsics.checkNotNullParameter(entity, "entity");
        this.c = entity;
        Context context = this.itemView.getContext();
        String content = entity.getContent();
        List<Position> position = entity.getPosition();
        if (content == null) {
            content = "";
        }
        if (context != null && !TextUtils.isEmpty(content) && position != null && !position.isEmpty()) {
            int iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.__res_0x7f061434);
            spannableString = new SpannableString(content);
            for (Position position2 : position) {
                if (position2 != null) {
                    C1345890l1E.LJFF(spannableString, position2.getBegin(), position2.getEnd() + 1, iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2);
                }
            }
        } else {
            spannableString = new SpannableString(content);
        }
        this.a.setText(spannableString);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C287520B8p(View itemView, final InterfaceC287460B8j interfaceC287460B8j) {
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.zh3);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        ViewGroup viewGroup = (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        this.b = viewGroup;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id._3cg_res_0x7f0abebc);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        TextView textView = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        this.a = textView;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.nm3);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        SugCompletionView sugCompletionView = (SugCompletionView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        sugCompletionView.setKeyboardDismissHandler(new C04EZ() { // from class: X.0B8k
            @Override // X.C04EZ
            public final void e1() {
                InterfaceC287460B8j interfaceC287460B8j2 = interfaceC287460B8j;
                if (interfaceC287460B8j2 != null) {
                    interfaceC287460B8j2.dismissKeyBoard();
                }
            }

            @Override // X.C04EZ
            public final void f1(boolean z) {
                InterfaceC287460B8j interfaceC287460B8j2 = interfaceC287460B8j;
                if (interfaceC287460B8j2 != null) {
                    interfaceC287460B8j2.f3(!z);
                }
            }
        });
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(itemView, new C287510B8o(this, interfaceC287460B8j));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(sugCompletionView, new ACListenerS19S0200000_6(this, interfaceC287460B8j, 110));
        ViewGroup.LayoutParams layoutParams = viewGroup.getLayoutParams();
        Intrinsics.checkNotNullExpressionValue(layoutParams, "getLayoutParams(...)");
        textView.setTextSize(16.0f);
        UIUtils.updateLayout(viewGroup, layoutParams.width, UnitUtils.dp2px(44.0d));
    }
}
