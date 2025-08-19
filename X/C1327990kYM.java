package X;

import Y.ACListenerS40S0100000_2;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.dmt.ui.common.views.CommonItemView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.profile.util.ProfileLargeFontModeUtil;
import com.ss.android.ugc.aweme.profile.util.extensions.LayoutParamExtensionsKt;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__MutableCollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0kYM, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1327990kYM extends RecyclerView.Adapter<RecyclerView.ViewHolder> implements C0XMP<C0XMW> {
    public boolean a;
    public final View.OnClickListener b;
    public final View.OnClickListener c;
    public final View.OnClickListener d;
    public boolean e;
    public List<C400140Ffl> f;
    public String g;

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        List<C400140Ffl> list = this.f;
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            List<C1327980kYL> listLIZ = ((C400140Ffl) it.next()).LIZ();
            if (listLIZ == null) {
                listLIZ = new ArrayList<>();
            }
            CollectionsKt__MutableCollectionsKt.addAll(arrayList, listLIZ);
        }
        return arrayList.size() + (this.a ? 1 : 0);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemViewType(int i) {
        if (this.a && i == 0) {
            return 0;
        }
        return 1;
    }

    @Override // X.C0XMP
    public final RecyclerView.ViewHolder LLJLLL(ViewGroup parent) throws Throwable {
        Intrinsics.checkNotNullParameter(parent, "parent");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d2b5c, parent, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        return new C0XMW(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
    }

    @Override // X.C0XMP
    public final long LJIIJJI(int i) {
        char cCharValue;
        char[] charArray = LLLLJI(i).getFirst().toCharArray();
        Intrinsics.checkNotNullExpressionValue(charArray, "toCharArray(...)");
        Character chFirstOrNull = ArraysKt___ArraysKt.firstOrNull(charArray);
        if (chFirstOrNull != null && 'A' <= (cCharValue = chFirstOrNull.charValue()) && cCharValue < '[') {
            return chFirstOrNull.charValue();
        }
        return -1L;
    }

    public final void LLLLIL(CommonItemView commonItemView) {
        if (commonItemView == null) {
            return;
        }
        ImageView ivwRight = commonItemView.getIvwRight();
        if (ivwRight != null) {
            LayoutParamExtensionsKt.LJII(0, ivwRight);
        }
        ProfileLargeFontModeUtil profileLargeFontModeUtil = ProfileLargeFontModeUtil.LIZ;
        profileLargeFontModeUtil.LIZLLL(20, commonItemView.getIvwLeft());
        TextView tvwLeft = commonItemView.getTvwLeft();
        if (tvwLeft != null) {
            tvwLeft.setTextSize(0, ProfileLargeFontModeUtil.LJIIZILJ(15));
        }
        TextView tvwRight = commonItemView.getTvwRight();
        if (tvwRight != null) {
            tvwRight.setTextSize(0, ProfileLargeFontModeUtil.LJIIZILJ(15));
        }
        profileLargeFontModeUtil.LIZLLL(20, commonItemView.getIvwRight());
    }

    public final Pair<String, C1327980kYL> LLLLJI(int i) {
        int size;
        int size2;
        C1327980kYL c1327980kYL;
        boolean z = this.a;
        String str = "";
        if (z && i == 0) {
            return new Pair<>("", new C1327980kYL());
        }
        int i2 = 0;
        int i3 = 0;
        for (C400140Ffl c400140Ffl : this.f) {
            List<C1327980kYL> listLIZ = c400140Ffl.LIZ();
            if (listLIZ != null) {
                size = listLIZ.size();
            } else {
                size = 0;
            }
            i2 += size;
            int i4 = i - (z ? 1 : 0);
            if (i3 <= i4 && i4 < i2) {
                String strLIZIZ = c400140Ffl.LIZIZ();
                if (strLIZIZ != null) {
                    str = strLIZIZ;
                }
                List<C1327980kYL> listLIZ2 = c400140Ffl.LIZ();
                if (listLIZ2 == null || (c1327980kYL = listLIZ2.get(i4 - i3)) == null) {
                    c1327980kYL = new C1327980kYL();
                }
                return new Pair<>(str, c1327980kYL);
            }
            List<C1327980kYL> listLIZ3 = c400140Ffl.LIZ();
            if (listLIZ3 != null) {
                size2 = listLIZ3.size();
            } else {
                size2 = 0;
            }
            i3 += size2;
        }
        return new Pair<>("", new C1327980kYL());
    }

    @Override // X.C0XMP
    public final void LJIJJ(int i, RecyclerView.ViewHolder viewHolder) {
        C0XMW holder = (C0XMW) viewHolder;
        Intrinsics.checkNotNullParameter(holder, "holder");
        holder.a.setText(LLLLJI(i).getFirst());
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder holder, int i) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        if (holder instanceof C1328000kYN) {
            ((C1328000kYN) holder).a.setLeftText(this.g);
            return;
        }
        if (!(holder instanceof C1328010kYO)) {
            return;
        }
        C1327980kYL second = LLLLJI(i).getSecond();
        holder.itemView.setTag(second);
        C1328010kYO c1328010kYO = (C1328010kYO) holder;
        c1328010kYO.a.setLeftText(second.LJ());
        CommonItemView commonItemView = c1328010kYO.a;
        List<C400140Ffl> listLIZ = second.LIZ();
        int i2 = 0;
        if (listLIZ != null && (!listLIZ.isEmpty())) {
            i2 = R.drawable.__res_0x7f0873c5;
        }
        commonItemView.setRightIconRes(i2);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int i) throws Throwable {
        Intrinsics.checkNotNullParameter(parent, "parent");
        if (i == 0) {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d2b1c, parent, false);
            Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
            C1328000kYN c1328000kYN = new C1328000kYN(this, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, this.e);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(c1328000kYN.b, this.b);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(c1328000kYN.a, this.c);
            return c1328000kYN;
        }
        CommonItemView commonItemView = new CommonItemView(parent.getContext(), null);
        commonItemView.setUseItemDefaultPadding(false);
        int iDip2Px = (int) UIUtils.dip2Px(commonItemView.getContext(), 16.0f);
        commonItemView.setPadding(iDip2Px, iDip2Px, (int) UIUtils.dip2Px(commonItemView.getContext(), 24.0f), iDip2Px);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(commonItemView, this.d);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(commonItemView, new ViewGroup.LayoutParams(-1, -2));
        commonItemView.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(commonItemView.getContext().getResources(), R.color.__res_0x7f060004));
        commonItemView.setRightIconTint(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(commonItemView.getContext().getResources(), R.color.__res_0x7f060198));
        return new C1328010kYO(this, commonItemView);
    }

    public C1327990kYM(boolean z, ACListenerS40S0100000_2 onDontSetYetClickListener, ACListenerS40S0100000_2 onCurrentLocationClickListener, ACListenerS40S0100000_2 onItemClickListener) {
        Intrinsics.checkNotNullParameter(onDontSetYetClickListener, "onDontSetYetClickListener");
        Intrinsics.checkNotNullParameter(onCurrentLocationClickListener, "onCurrentLocationClickListener");
        Intrinsics.checkNotNullParameter(onItemClickListener, "onItemClickListener");
        this.a = z;
        this.b = onDontSetYetClickListener;
        this.c = onCurrentLocationClickListener;
        this.d = onItemClickListener;
        this.f = CollectionsKt__CollectionsKt.emptyList();
    }
}
