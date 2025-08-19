package com.bytedance.android.live.broadcast.toolbar;

import X.AbstractC1905307Ro;
import X.C07RO;
import X.C07RT;
import X.C0XF0;
import X.C1444040nZX;
import X.C1444070nZa;
import X.C1581000r8R;
import X.C1592980rRl;
import X.C18495076c;
import X.C1903907Ra;
import X.C1904207Rd;
import X.C1906307Ry;
import X.C1906407Rz;
import X.C849740XEz;
import X.InterfaceC1950507dk;
import Y.ACListenerS17S0200000_3;
import Y.ACListenerS40S0100000_2;
import Y.ACListenerS42S0200000_30;
import Y.ACListenerS43S0100000_6;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.TextView;
import androidx.core.view.AccessibilityDelegateCompat;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import androidx.fragment.app.FragmentManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.live.broadcast.preview.toolbar.BasePreviewToolbarItem;
import com.bytedance.android.live.broadcast.preview.toolbar.PreviewSimpleToolbarItem;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.ImageUtil;
import com.bytedance.android.live.core.utils.LayoutParamExtensionsKt;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.livesdk.LiveAccessibilityHelper;
import com.bytedance.android.livesdk.LiveDialogFragment;
import com.bytedance.android.livesdk.chatroom.ui.LiveSwitchButton;
import com.bytedance.android.livesdk.chatroom.ui.setting.ECReplaySettingItem;
import com.bytedance.android.livesdk.interactivity.service.richcontent.LiveRichContentEngine;
import com.bytedance.android.livesdk.utils.IsNotNullOrEmptyKt;
import com.bytedance.android.livesdkapi.message.Text;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import java.util.ArrayList;
import java.util.List;
import kotlin.Pair;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.ALambdaS861S0100000_30;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONException;

/* loaded from: classes34.dex */
public final class PreviewToolbarMoreDialog extends LiveDialogFragment implements InterfaceC1950507dk {
    public PreviewToolbarDataContext dataContext;
    public TextView dialogTitle;
    public C849740XEz listAdapter;
    public RecyclerView rvSettingView;
    public String titleText;
    public TextView useInstructions;
    public String configName = "";
    public String schema = "";
    public List<AbstractC1905307Ro> dataList = new ArrayList();

    @Override // X.InterfaceC1950507dk
    public void jumpSubpage(int i) {
    }

    @Override // X.InterfaceC1950507dk
    public void dismissDialog() {
        dismiss();
    }

    @Override // X.InterfaceC1950507dk
    public C849740XEz listAdapter() {
        return this.listAdapter;
    }

    @Override // X.InterfaceC1950507dk
    public void refreshSettingItems() {
        refreshItems();
    }

    @Override // com.bytedance.android.livesdk.LiveDialogFragment, androidx.fragment.app.DialogFragment
    public void dismiss() {
        this.dataList.clear();
        super.dismiss();
    }

    private final void initItems() {
        List<AbstractC1905307Ro> listEmptyList;
        C849740XEz c849740XEz = this.listAdapter;
        if (c849740XEz != null) {
            this.dataList.clear();
            List<AbstractC1905307Ro> list = this.dataList;
            PreviewToolbarDataContext previewToolbarDataContext = this.dataContext;
            if (previewToolbarDataContext != null) {
                listEmptyList = previewToolbarDataContext.LIZJ(this.configName, this);
            } else {
                listEmptyList = CollectionsKt__CollectionsKt.emptyList();
            }
            list.addAll(listEmptyList);
            for (AbstractC1905307Ro abstractC1905307Ro : this.dataList) {
                if (!(abstractC1905307Ro instanceof C1906407Rz)) {
                    abstractC1905307Ro.b = true;
                }
            }
            c849740XEz.setItems(this.dataList);
            c849740XEz.notifyDataSetChanged();
        }
    }

    private final void refreshItems() {
        List<AbstractC1905307Ro> listEmptyList;
        C849740XEz c849740XEz = this.listAdapter;
        if (c849740XEz != null) {
            this.dataList.clear();
            List<AbstractC1905307Ro> list = this.dataList;
            PreviewToolbarDataContext previewToolbarDataContext = this.dataContext;
            if (previewToolbarDataContext != null) {
                listEmptyList = previewToolbarDataContext.LIZJ(this.configName, this);
            } else {
                listEmptyList = CollectionsKt__CollectionsKt.emptyList();
            }
            list.addAll(listEmptyList);
            c849740XEz.setItems(this.dataList);
            c849740XEz.notifyDataSetChanged();
        }
    }

    @Override // com.bytedance.android.livesdk.LiveDialogFragment, androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setStyle(1, R.style.__res_0x7f120b79);
    }

    @Override // com.bytedance.android.livesdk.LiveDialogFragment, com.bytedance.android.livesdk.widget.LiveBottomSheetDialogFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        this.dialogTitle = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.title);
        this.useInstructions = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._3za_res_0x7f0ac25a);
        if (IsNotNullOrEmptyKt.isNotNullOrEmpty(this.schema)) {
            TextView textView = this.useInstructions;
            if (textView != null) {
                UtilityKotlinExtentionsKt.LJIL(textView);
            }
            TextView textView2 = this.useInstructions;
            if (textView2 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView2, new ACListenerS40S0100000_2(this, 241));
            }
        }
        this.rvSettingView = (RecyclerView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.ulc);
        String str = this.titleText;
        if (str != null && !StringsKt__StringsKt.isBlank(str)) {
            TextView textView3 = this.dialogTitle;
            if (textView3 != null) {
                UtilityKotlinExtentionsKt.LJIL(textView3);
            }
            TextView textView4 = this.dialogTitle;
            if (textView4 != null) {
                textView4.setText(this.titleText);
            }
        } else {
            TextView textView5 = this.dialogTitle;
            if (textView5 != null) {
                UtilityKotlinExtentionsKt.LJIJI(textView5);
            }
        }
        if (this.listAdapter == null) {
            C849740XEz c849740XEz = new C849740XEz();
            c849740XEz.LLLLJI(C1906407Rz.class, new C0XF0<C1906407Rz, C1906307Ry>() { // from class: X.07Rx
                @Override // X.C0XF0
                public final RecyclerView.ViewHolder LIZLLL(LayoutInflater inflater, ViewGroup parent) throws Throwable {
                    Intrinsics.checkNotNullParameter(inflater, "inflater");
                    Intrinsics.checkNotNullParameter(parent, "parent");
                    View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d4046, parent, false);
                    Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
                    return new C1906307Ry(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
                }

                @Override // X.C0XF0
                public final void LIZIZ(RecyclerView.ViewHolder viewHolder, C1906407Rz c1906407Rz) {
                    TextView textView6;
                    C1906307Ry holder = (C1906307Ry) viewHolder;
                    C1906407Rz item = c1906407Rz;
                    Intrinsics.checkNotNullParameter(holder, "holder");
                    Intrinsics.checkNotNullParameter(item, "item");
                    holder.getClass();
                    TextView textView7 = holder.a;
                    if (textView7 != null) {
                        textView7.setText(item.h);
                    }
                    if (item.a == -1 && (textView6 = holder.a) != null) {
                        LayoutParamExtensionsKt.LJIILJJIL(C1621630sBy.LIZJ(8.0f), textView6);
                    }
                    holder.itemView.setFocusable(true);
                    holder.itemView.setClickable(true);
                }
            });
            c849740XEz.LLLLJI(PreviewSimpleToolbarItem.class, new C0XF0<T, C1444070nZa>() { // from class: X.0nZS
                @Override // X.C0XF0
                public final void LJ(RecyclerView.ViewHolder viewHolder) throws JSONException {
                    RecyclerView.LayoutManager layoutManager;
                    C1444000nZT holder = (C1444000nZT) viewHolder;
                    Intrinsics.checkNotNullParameter(holder, "holder");
                    BasePreviewToolbarItem basePreviewToolbarItem = holder.i;
                    if (basePreviewToolbarItem != null && basePreviewToolbarItem.b && (basePreviewToolbarItem instanceof PreviewSimpleToolbarItem)) {
                        View itemView = holder.itemView;
                        Intrinsics.checkNotNullExpressionValue(itemView, "itemView");
                        if (itemView.getParent() instanceof RecyclerView) {
                            ViewParent parent = itemView.getParent();
                            Intrinsics.checkNotNull(parent, "null cannot be cast to non-null type androidx.recyclerview.widget.RecyclerView");
                            RecyclerView recyclerView = (RecyclerView) parent;
                            if (recyclerView != null && (layoutManager = recyclerView.getLayoutManager()) != null && (layoutManager instanceof LinearLayoutManager)) {
                                int adapterPosition = holder.getAdapterPosition();
                                int iFindFirstCompletelyVisibleItemPosition = ((LinearLayoutManager) layoutManager).findFirstCompletelyVisibleItemPosition();
                                int i = iFindFirstCompletelyVisibleItemPosition + 8;
                                if (iFindFirstCompletelyVisibleItemPosition <= adapterPosition && adapterPosition <= i) {
                                    ((PreviewSimpleToolbarItem) basePreviewToolbarItem).LJJI();
                                    basePreviewToolbarItem.b = false;
                                }
                            }
                        }
                    }
                }

                @Override // X.C0XF0
                public final RecyclerView.ViewHolder LIZLLL(LayoutInflater inflater, ViewGroup parent) throws Throwable {
                    Intrinsics.checkNotNullParameter(inflater, "inflater");
                    Intrinsics.checkNotNullParameter(parent, "parent");
                    View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d4044, parent, false);
                    Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
                    return new C1444000nZT(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate) { // from class: X.0nZa
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
                            Intrinsics.checkNotNullParameter(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "itemView");
                        }
                    };
                }

                @Override // X.C0XF0
                public final void LIZIZ(RecyclerView.ViewHolder viewHolder, Object obj) {
                    boolean z;
                    C1444070nZa holder = (C1444070nZa) viewHolder;
                    PreviewSimpleToolbarItem item = (PreviewSimpleToolbarItem) obj;
                    Intrinsics.checkNotNullParameter(holder, "holder");
                    Intrinsics.checkNotNullParameter(item, "item");
                    holder.getClass();
                    if (item.x) {
                        holder.a.setImageAlpha(255);
                        holder.g.setImageAlpha(255);
                        int iH2 = C1444000nZT.h2(50);
                        holder.b.setTextColor(C1444000nZT.h2(100));
                        holder.c.setTextColor(iH2);
                        holder.f.setTextColor(iH2);
                    } else {
                        holder.a.setImageAlpha(86);
                        holder.g.setImageAlpha(86);
                        int iH22 = C1444000nZT.h2(34);
                        int iH23 = C1444000nZT.h2(17);
                        holder.b.setTextColor(iH22);
                        holder.c.setTextColor(iH23);
                        holder.f.setTextColor(iH23);
                    }
                    ImageModel imageModel = item.o;
                    int iLIZJ = 0;
                    if (imageModel == null) {
                        UtilityKotlinExtentionsKt.LJIJI(holder.a);
                    } else {
                        UtilityKotlinExtentionsKt.LJIL(holder.a);
                        ImageUtil.LJ(holder.a, imageModel, 0);
                    }
                    holder.b.setText(item.p);
                    String str2 = item.q;
                    if (str2 != null && !StringsKt__StringsKt.isBlank(str2)) {
                        UtilityKotlinExtentionsKt.LJIL(holder.c);
                        holder.c.setText(str2);
                    } else {
                        UtilityKotlinExtentionsKt.LJIJI(holder.c);
                    }
                    holder.i2(item.r);
                    if (item.j == 1) {
                        UtilityKotlinExtentionsKt.LJIL(holder.h);
                        UtilityKotlinExtentionsKt.LJIJI(holder.e);
                        holder.h.setChecked(item.h.l);
                    } else {
                        UtilityKotlinExtentionsKt.LJIJI(holder.h);
                        UtilityKotlinExtentionsKt.LJIL(holder.e);
                        holder.i2(item.r);
                    }
                    UtilityKotlinExtentionsKt.LJJIFFI(holder.d, item.LJII());
                    holder.i = item;
                    int i = item.a;
                    holder.itemView.setBackgroundResource(C1441540nVV.LIZLLL(i));
                    View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(holder.itemView, R.id.ulb);
                    if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                        if (i != 1 && i != 2) {
                            z = false;
                        } else {
                            z = true;
                        }
                        UtilityKotlinExtentionsKt.LJJIFFI(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, z);
                    }
                    View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(holder.itemView, R.id.ulb);
                    if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 != null) {
                        if (i != 1 && i != 2) {
                            UtilityKotlinExtentionsKt.LJIJI(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2);
                        } else {
                            UtilityKotlinExtentionsKt.LJIL(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2);
                            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(holder.itemView, R.id.ujn);
                            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 != null && viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3.getVisibility() == 0) {
                                iLIZJ = C1621630sBy.LIZJ(48.0f);
                            }
                            LayoutParamExtensionsKt.LJIIL(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, iLIZJ);
                        }
                    }
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(holder.itemView, new ACListenerS42S0200000_30(item, holder, 5));
                }
            });
            c849740XEz.LLLLJI(C1904207Rd.class, new C0XF0<T, C07RT>() { // from class: X.07Rc
                @Override // X.C0XF0
                public final void LJ(RecyclerView.ViewHolder viewHolder) throws JSONException {
                    C1905207Rn holder = (C1905207Rn) viewHolder;
                    Intrinsics.checkNotNullParameter(holder, "holder");
                    holder.j2();
                }

                @Override // X.C0XF0
                public final RecyclerView.ViewHolder LIZLLL(LayoutInflater inflater, ViewGroup parent) throws Throwable {
                    Intrinsics.checkNotNullParameter(inflater, "inflater");
                    Intrinsics.checkNotNullParameter(parent, "parent");
                    View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d4045, parent, false);
                    Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
                    C07RT c07rt = new C07RT(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
                    c07rt.e.setEnableEffect(false);
                    return c07rt;
                }

                @Override // X.C0XF0
                public final void LIZIZ(RecyclerView.ViewHolder viewHolder, Object obj) {
                    float f;
                    TextView textView6;
                    boolean z;
                    final C07RT holder = (C07RT) viewHolder;
                    final C1904207Rd item = (C1904207Rd) obj;
                    Intrinsics.checkNotNullParameter(holder, "holder");
                    Intrinsics.checkNotNullParameter(item, "item");
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(item.h);
                    sb.append(", check: ");
                    sb.append(item.n);
                    sb.append(", holder: ");
                    sb.append(holder.hashCode());
                    ALogger.d("SwitchSettingItem", StringBuilderCache.release(sb));
                    item.LJFF();
                    int i = item.a;
                    holder.itemView.setBackgroundResource(C1441540nVV.LIZLLL(i));
                    View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(holder.itemView, R.id.ulb);
                    if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                        if (i != 1 && i != 2) {
                            z = false;
                        } else {
                            z = true;
                        }
                        UtilityKotlinExtentionsKt.LJJIFFI(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, z);
                    }
                    holder.h2(item);
                    holder.d = item;
                    LiveSwitchButton liveSwitchButton = holder.e;
                    liveSwitchButton.setOnCheckedChangeListener(null);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(liveSwitchButton, null);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(holder.itemView, null);
                    holder.e.setChecked(item.n);
                    holder.e.setEnableTouchEvent(false);
                    holder.e.setClickable(true);
                    if (item.l) {
                        f = 1.0f;
                    } else {
                        f = 0.5f;
                    }
                    liveSwitchButton.setAlpha(f);
                    holder.g.setVisibility(8);
                    View.OnClickListener onClickListenerLJII = item.LJII();
                    if (onClickListenerLJII != null) {
                        holder.g.setVisibility(0);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(holder.g, onClickListenerLJII);
                    }
                    TextView textView7 = holder.f;
                    if (textView7 != null) {
                        textView7.setVisibility(8);
                    }
                    Pair<String, View.OnClickListener> pairLJI = item.LJI();
                    if (pairLJI != null && (textView6 = holder.f) != null) {
                        textView6.setVisibility(0);
                        textView6.setText(pairLJI.getFirst());
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView6, pairLJI.getSecond());
                    }
                    if (LiveAccessibilityHelper.LJIIIZ(C937140aNx.LIZ())) {
                        holder.e.setEnableTouchEvent(true);
                        holder.e.setClickable(false);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(holder.itemView, new ACListenerS17S0200000_3(item, holder, 9));
                    } else {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(holder.e, new ACListenerS17S0200000_3(item, holder, 10));
                    }
                    holder.itemView.setFocusable(true);
                    holder.itemView.setClickable(true);
                    LiveAccessibilityHelper.LIZLLL(holder.itemView, new AccessibilityDelegateCompat() { // from class: X.07Rf
                        @Override // androidx.core.view.AccessibilityDelegateCompat
                        public final void onInitializeAccessibilityNodeInfo(View host, AccessibilityNodeInfoCompat info) {
                            String str2;
                            Intrinsics.checkNotNullParameter(host, "host");
                            Intrinsics.checkNotNullParameter(info, "info");
                            super.onInitializeAccessibilityNodeInfo(host, info);
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append(item.h);
                            sb2.append(item.i);
                            sb2.append("开关 ");
                            if (holder.e.isChecked()) {
                                str2 = "开启";
                            } else {
                                str2 = "关闭";
                            }
                            sb2.append(str2);
                            info.setContentDescription(StringBuilderCache.release(sb2));
                            info.setRoleDescription(item.i);
                        }
                    });
                }
            });
            c849740XEz.LLLLJI(C18495076c.class, new C0XF0<T, C07RO>() { // from class: X.07RP
                @Override // X.C0XF0
                public final void LJ(RecyclerView.ViewHolder viewHolder) throws JSONException {
                    C1905207Rn holder = (C1905207Rn) viewHolder;
                    Intrinsics.checkNotNullParameter(holder, "holder");
                    holder.j2();
                }

                @Override // X.C0XF0
                public final RecyclerView.ViewHolder LIZLLL(LayoutInflater inflater, ViewGroup parent) throws Throwable {
                    Intrinsics.checkNotNullParameter(inflater, "inflater");
                    Intrinsics.checkNotNullParameter(parent, "parent");
                    View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d3d37, parent, false);
                    Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
                    return new C07RO(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
                }

                @Override // X.C0XF0
                public final void LIZIZ(RecyclerView.ViewHolder viewHolder, Object obj) {
                    C1905207Rn holder = (C1905207Rn) viewHolder;
                    C18495076c item = (C18495076c) obj;
                    Intrinsics.checkNotNullParameter(holder, "holder");
                    Intrinsics.checkNotNullParameter(item, "item");
                    holder.getClass();
                    holder.h2(item);
                    holder.d = item;
                    int i = item.a;
                    holder.itemView.setBackgroundResource(C1441540nVV.LIZLLL(i));
                    View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(holder.itemView, R.id.ulb);
                    if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                        boolean z = true;
                        if (i != 1 && i != 2) {
                            z = false;
                        }
                        UtilityKotlinExtentionsKt.LJJIFFI(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, z);
                    }
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(holder.itemView, item.n);
                }
            });
            c849740XEz.LLLLJI(C1444040nZX.class, new C0XF0<C1444040nZX, C1581000r8R>() { // from class: X.0r8Q
                @Override // X.C0XF0
                public final RecyclerView.ViewHolder LIZLLL(LayoutInflater inflater, ViewGroup parent) throws Throwable {
                    Intrinsics.checkNotNullParameter(inflater, "inflater");
                    Intrinsics.checkNotNullParameter(parent, "parent");
                    View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d3d15, parent, false);
                    Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
                    return new C1581000r8R(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
                }

                @Override // X.C0XF0
                public final void LIZIZ(RecyclerView.ViewHolder viewHolder, C1444040nZX c1444040nZX) {
                    final C1581000r8R holder = (C1581000r8R) viewHolder;
                    final C1444040nZX item = c1444040nZX;
                    Intrinsics.checkNotNullParameter(holder, "holder");
                    Intrinsics.checkNotNullParameter(item, "item");
                    if (holder.a == null) {
                        holder.a = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(holder.itemView, R.id.v9b);
                    }
                    ALambdaS861S0100000_30 aLambdaS861S0100000_30 = new ALambdaS861S0100000_30(item, 228);
                    TextView textView6 = holder.a;
                    if (textView6 != null) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView6, new ACListenerS43S0100000_6(aLambdaS861S0100000_30, 75));
                    }
                    Text text = item.h;
                    if (text != null) {
                        LiveRichContentEngine.LIZ().LIZ().LIZJ(C1589310rLq.LIZ(text, null, 1.0f), new C1589490rM8(0.0f, false, 7), new InterfaceC1595970rWa() { // from class: com.bytedance.android.live.broadcast.toolbar.binding.BottomRichTextDescViewHolder$bindText$2$1
                            @Override // X.InterfaceC1595970rWa
                            public final void LIZIZ(C1592980rRl rendResult) {
                                Intrinsics.checkNotNullParameter(rendResult, "rendResult");
                            }

                            @Override // X.InterfaceC1595970rWa
                            public final void LIZLLL(C1592980rRl rendResult) {
                                Intrinsics.checkNotNullParameter(rendResult, "rendResult");
                                TextView textView7 = holder.a;
                                if (textView7 != null) {
                                    textView7.setText(rendResult.LIZ);
                                }
                                C1581000r8R c1581000r8R = holder;
                                ALambdaS861S0100000_30 aLambdaS861S0100000_302 = new ALambdaS861S0100000_30(item, 229);
                                TextView textView8 = c1581000r8R.a;
                                if (textView8 != null) {
                                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView8, new ACListenerS43S0100000_6(aLambdaS861S0100000_302, 75));
                                }
                            }
                        });
                    }
                }
            });
            c849740XEz.LLLLJI(ECReplaySettingItem.class, new C0XF0<T, C1903907Ra>() { // from class: X.07RY
                @Override // X.C0XF0
                public final void LJ(RecyclerView.ViewHolder viewHolder) throws JSONException {
                    C1905207Rn holder = (C1905207Rn) viewHolder;
                    Intrinsics.checkNotNullParameter(holder, "holder");
                    holder.j2();
                }

                @Override // X.C0XF0
                public final RecyclerView.ViewHolder LIZLLL(LayoutInflater inflater, ViewGroup parent) throws Throwable {
                    Intrinsics.checkNotNullParameter(inflater, "inflater");
                    Intrinsics.checkNotNullParameter(parent, "parent");
                    View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d3d36, parent, false);
                    Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
                    return new C1903907Ra(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
                }

                @Override // X.C0XF0
                public final void LIZIZ(RecyclerView.ViewHolder viewHolder, Object obj) {
                    C1905207Rn holder = (C1905207Rn) viewHolder;
                    C07RZ item = (C07RZ) obj;
                    Intrinsics.checkNotNullParameter(holder, "holder");
                    Intrinsics.checkNotNullParameter(item, "item");
                    holder.getClass();
                    holder.h2(item);
                    holder.d = item;
                    int i = item.a;
                    holder.itemView.setBackgroundResource(C1441540nVV.LIZLLL(i));
                    View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(holder.itemView, R.id.ulb);
                    if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                        boolean z = true;
                        if (i != 1 && i != 2) {
                            z = false;
                        }
                        UtilityKotlinExtentionsKt.LJJIFFI(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, z);
                    }
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(holder.itemView, item.n);
                }
            });
            RecyclerView recyclerView = this.rvSettingView;
            if (recyclerView != null) {
                recyclerView.setAdapter(c849740XEz);
            }
            this.listAdapter = c849740XEz;
            initItems();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d4043, viewGroup, false);
    }

    public final void show(FragmentManager manager, String str, String str2, PreviewToolbarDataContext previewToolbarDataContext, String str3) {
        Intrinsics.checkNotNullParameter(manager, "manager");
        this.schema = str3;
        super.show(manager, str);
        this.configName = str;
        this.titleText = str2;
        this.dataContext = previewToolbarDataContext;
    }
}
