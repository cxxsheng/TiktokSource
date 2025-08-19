package com.bytedance.android.livesdk.interactivity.chatchannel.widget.invite.adapter;

import X.C0XF0;
import X.C1585330rFQ;
import X.C1585380rFV;
import X.C1585520rFj;
import X.C1585550rFm;
import X.C1606010rmm;
import X.InterfaceC1485560oeV;
import X.InterfaceC1585530rFk;
import Y.ACListenerS40S0100000_2;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.CompoundButton;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.core.view.AccessibilityDelegateCompat;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.utils.ImageLoader;
import com.bytedance.android.livesdk.LiveAccessibilityHelper;
import com.bytedance.android.livesdk.widget.TransparentCircleIconView;
import com.bytedance.android.uicomponent.compoundbutton.TranslucentCheckBox;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.service.model.IMContact;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS863S0100000_32;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes27.dex */
public final class InviteeGroupChatViewBinder extends C0XF0<C1585330rFQ, ItemViewHolder> {

    public static final class ItemViewHolder extends RecyclerView.ViewHolder {
        public final TransparentCircleIconView a;
        public final TextView b;
        public final ImageView c;
        public final TranslucentCheckBox d;
        public C1585330rFQ e;
        public InterfaceC1485560oeV f;
        public final Lazy g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ItemViewHolder(View itemView) {
            super(itemView);
            Intrinsics.checkNotNullParameter(itemView, "itemView");
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.hzz);
            Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
            this.a = (TransparentCircleIconView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.h12);
            Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
            this.b = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.j9o);
            Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
            this.c = (ImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.j99);
            Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, "findViewById(...)");
            TranslucentCheckBox translucentCheckBox = (TranslucentCheckBox) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
            this.d = translucentCheckBox;
            this.g = LazyKt__LazyJVMKt.lazy(new ALambdaS863S0100000_32(this, 238));
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(itemView, new ACListenerS40S0100000_2(this, 726));
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnCheckedChangeListener(translucentCheckBox, new CompoundButton.OnCheckedChangeListener() { // from class: X.0rFd
                @Override // android.widget.CompoundButton.OnCheckedChangeListener
                public final void onCheckedChanged(CompoundButton compoundButton, boolean z) {
                    C1585330rFQ c1585330rFQ = this.a.e;
                    if (c1585330rFQ != null) {
                        c1585330rFQ.LIZIZ = z;
                        InterfaceC1585430rFa interfaceC1585430rFa = c1585330rFQ.LIZJ;
                        if (interfaceC1585430rFa != null) {
                            interfaceC1585430rFa.se(c1585330rFQ, z);
                        }
                    }
                }
            });
            if (itemView instanceof ViewGroup) {
                ViewGroup viewGroup = (ViewGroup) itemView;
                int childCount = viewGroup.getChildCount();
                for (int i = 0; i < childCount; i++) {
                    LiveAccessibilityHelper.LJIIIIZZ(viewGroup.getChildAt(i));
                }
            }
            LiveAccessibilityHelper.LIZLLL(itemView, new AccessibilityDelegateCompat() { // from class: X.0rFe
                @Override // androidx.core.view.AccessibilityDelegateCompat
                public final void onInitializeAccessibilityNodeInfo(View host, AccessibilityNodeInfoCompat info) {
                    String str;
                    C1585380rFV c1585380rFV;
                    Intrinsics.checkNotNullParameter(host, "host");
                    Intrinsics.checkNotNullParameter(info, "info");
                    super.onInitializeAccessibilityNodeInfo(host, info);
                    C1585330rFQ c1585330rFQ = this.a.e;
                    if (c1585330rFQ == null || (c1585380rFV = c1585330rFQ.LIZ) == null || (str = c1585380rFV.LJFF) == null) {
                        str = "未知群组";
                    }
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(str);
                    sb.append("，上次聊过，");
                    sb.append(C1621630sBy.LJJIII(R.string.__res_0x7f11931d));
                    info.setContentDescription(StringBuilderCache.release(sb));
                    info.setClassName(Button.class.getName());
                    info.setSelected(this.a.d.isChecked());
                }
            });
        }
    }

    @Override // X.C0XF0
    public final RecyclerView.ViewHolder LIZLLL(LayoutInflater inflater, ViewGroup parent) throws Throwable {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        Intrinsics.checkNotNullParameter(parent, "parent");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d3ccf, parent, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        return new ItemViewHolder(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
    }

    @Override // X.C0XF0
    public final void LIZIZ(RecyclerView.ViewHolder viewHolder, C1585330rFQ c1585330rFQ) {
        C1585520rFj c1585520rFj;
        Fragment fragment;
        ItemViewHolder holder = (ItemViewHolder) viewHolder;
        C1585330rFQ groupChat = c1585330rFQ;
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(groupChat, "groupChat");
        holder.getClass();
        holder.e = groupChat;
        C1585380rFV c1585380rFV = groupChat.LIZ;
        ImageLoader.LJFF(holder.a, c1585380rFV.LJI);
        holder.b.setText(c1585380rFV.LJFF);
        holder.d.setChecked(groupChat.LIZIZ);
        if (holder.f == null && (fragment = groupChat.LIZLLL) != null) {
            holder.f = C1606010rmm.LIZIZ.user().createIContactActiveViewHolder(fragment, holder.c);
        }
        InterfaceC1485560oeV interfaceC1485560oeV = holder.f;
        if (interfaceC1485560oeV != null) {
            InterfaceC1585530rFk interfaceC1585530rFk = (InterfaceC1585530rFk) holder.g.getValue();
            C1585550rFm c1585550rFm = (C1585550rFm) interfaceC1485560oeV;
            Object obj = c1585380rFV.LIZ;
            if (obj instanceof IMContact) {
                if (interfaceC1585530rFk != null) {
                    c1585520rFj = new C1585520rFj(interfaceC1585530rFk);
                } else {
                    c1585520rFj = null;
                }
                c1585550rFm.LIZ.LIZ((IMContact) obj, c1585520rFj);
            }
        }
    }
}
