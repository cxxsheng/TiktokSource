package X;

import Y.ACListenerS18S0200000_4;
import Y.ACListenerS6S0300000_4;
import android.content.Context;
import android.text.SpannableString;
import android.text.style.ForegroundColorSpan;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.commerce.base.string.StringUtilKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.common.adapter.BaseAdapter;
import com.ss.android.ugc.aweme.feed.plato.business.mainarchitecture.uisize.utils.UiSizeChangeExtKt;
import com.ss.android.ugc.aweme.poi.model.Address;
import com.ss.android.ugc.aweme.poi.model.PoiStruct;
import com.ss.android.ugc.aweme.poi.model.feed.PoiClassRankBannerStruct;
import com.ss.android.ugc.aweme.poi.search.store.PoiStructBannerWrapper;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONObject;

/* renamed from: X.161S, reason: invalid class name */
/* loaded from: classes38.dex */
public final class C161S extends BaseAdapter<PoiStruct> implements InterfaceC1327750kXy {
    public String A;
    public String B;
    public C08NB C;
    public C161Q D;
    public final Context x;
    public String y;
    public PoiClassRankBannerStruct z;

    @Override // X.InterfaceC1327750kXy
    public final void LJJJIL(List<? extends PoiStruct> list) {
    }

    @Override // X.InterfaceC1327750kXy
    public final void setKeyword(String str) {
        this.y = str;
    }

    @Override // com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter
    public final int getBasicItemViewType(int i) {
        Object obj;
        List<T> list = this.mItems;
        if (list != 0) {
            obj = list.get(i);
        } else {
            obj = null;
        }
        return obj instanceof PoiStructBannerWrapper ? 1 : 0;
    }

    public C161S(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.x = context;
        this.A = "";
        this.B = "";
    }

    @Override // com.ss.android.ugc.aweme.common.adapter.BaseAdapter
    public final void setData(List<PoiStruct> list) {
        Intrinsics.checkNotNullParameter(list, "list");
        PoiClassRankBannerStruct poiClassRankBannerStruct = this.z;
        if (poiClassRankBannerStruct != null && C041T.LIZ(poiClassRankBannerStruct.getDescription()) && C041T.LIZ(poiClassRankBannerStruct.getTitle())) {
            list.add(0, new PoiStructBannerWrapper(poiClassRankBannerStruct));
        }
        super.setData(list);
    }

    @Override // com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter
    public final RecyclerView.ViewHolder onCreateBasicViewHolder(ViewGroup parent, int i) throws Throwable {
        Intrinsics.checkNotNullParameter(parent, "parent");
        if (i == 1) {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(this.x), R.layout.__res_0x7f0d2941, parent, false);
            Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
            return new C1359040lMR(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(this.x), R.layout.__res_0x7f0d2942, parent, false);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2);
        return new C161T(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter
    public final void onBindBasicViewHolder(RecyclerView.ViewHolder holder, int i) {
        PoiStruct poiStruct;
        C161T c161t;
        String extraInfo;
        String simpleAddr;
        String simpleAddr2;
        boolean z;
        String extraInfo2;
        C1359040lMR c1359040lMR;
        String title;
        Intrinsics.checkNotNullParameter(holder, "holder");
        int basicItemViewType = getBasicItemViewType(i);
        List<T> list = this.mItems;
        String description = null;
        if (list != 0) {
            poiStruct = (PoiStruct) list.get(i);
        } else {
            poiStruct = null;
        }
        if (basicItemViewType == 1) {
            if ((holder instanceof C1359040lMR) && (c1359040lMR = (C1359040lMR) holder) != null && (poiStruct instanceof PoiStructBannerWrapper)) {
                DmtTextView dmtTextView = c1359040lMR.a;
                PoiStructBannerWrapper poiStructBannerWrapper = (PoiStructBannerWrapper) poiStruct;
                PoiClassRankBannerStruct poiSearchBannerStruct = poiStructBannerWrapper.getPoiSearchBannerStruct();
                if (poiSearchBannerStruct != null) {
                    title = poiSearchBannerStruct.getTitle();
                } else {
                    title = null;
                }
                dmtTextView.setText(title);
                DmtTextView dmtTextView2 = c1359040lMR.b;
                PoiClassRankBannerStruct poiSearchBannerStruct2 = poiStructBannerWrapper.getPoiSearchBannerStruct();
                if (poiSearchBannerStruct2 != null) {
                    description = poiSearchBannerStruct2.getDescription();
                }
                dmtTextView2.setText(description);
                return;
            }
            return;
        }
        if (!(holder instanceof C161T) || (c161t = (C161T) holder) == null) {
            return;
        }
        String str = this.y;
        if (poiStruct != null) {
            String str2 = poiStruct.poiName;
            DmtTextView dmtTextView3 = c161t.a;
            if (str != null && str.length() > 0 && str2 != null && str2.length() > 0) {
                String lowerCase = str2.toLowerCase();
                Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
                String lowerCase2 = str.toLowerCase();
                Intrinsics.checkNotNullExpressionValue(lowerCase2, "toLowerCase(...)");
                if (StringsKt__StringsKt.contains$default((CharSequence) lowerCase, (CharSequence) lowerCase2, false, 2, (Object) null)) {
                    String lowerCase3 = str2.toLowerCase();
                    Intrinsics.checkNotNullExpressionValue(lowerCase3, "toLowerCase(...)");
                    String lowerCase4 = str.toLowerCase();
                    Intrinsics.checkNotNullExpressionValue(lowerCase4, "toLowerCase(...)");
                    int iIndexOf$default = StringsKt__StringsKt.indexOf$default((CharSequence) lowerCase3, lowerCase4, 0, false, 6, (Object) null);
                    SpannableString spannableString = new SpannableString(str2);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_SetSpanLancet_setSpan(spannableString, new ForegroundColorSpan(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(c161t.itemView.getContext(), R.color.__res_0x7f0600fd)), iIndexOf$default, str.length() + iIndexOf$default, 0);
                    str2 = spannableString;
                }
            }
            dmtTextView3.setText(str2);
            DmtTextView dmtTextView4 = c161t.b;
            Address address = poiStruct.address;
            if (address != null) {
                extraInfo = address.getExtraInfo();
            } else {
                extraInfo = null;
            }
            if (StringUtilKt.isNotNullOrEmpty(extraInfo)) {
                Address address2 = poiStruct.address;
                if (address2 != null) {
                    extraInfo2 = address2.getExtraInfo();
                } else {
                    extraInfo2 = null;
                }
                dmtTextView4.setText(extraInfo2);
                dmtTextView4.setVisibility(0);
            } else {
                Address address3 = poiStruct.address;
                if (address3 != null) {
                    simpleAddr = address3.getSimpleAddr();
                } else {
                    simpleAddr = null;
                }
                if (StringUtilKt.isNotNullOrEmpty(simpleAddr)) {
                    Address address4 = poiStruct.address;
                    if (address4 != null) {
                        simpleAddr2 = address4.getSimpleAddr();
                    } else {
                        simpleAddr2 = null;
                    }
                    dmtTextView4.setText(simpleAddr2);
                    dmtTextView4.setVisibility(0);
                } else {
                    dmtTextView4.setVisibility(8);
                }
            }
            DmtTextView dmtTextView5 = c161t.g;
            String str3 = poiStruct.distance;
            if (str3 != null && str3.length() != 0) {
                dmtTextView5.setVisibility(0);
                dmtTextView5.setText(poiStruct.distance);
            } else {
                dmtTextView5.setVisibility(8);
            }
            ConstraintLayout.LayoutParams layoutParams = new ConstraintLayout.LayoutParams(0, 0);
            if (C161U.LIZ) {
                ((ViewGroup.MarginLayoutParams) layoutParams).height = UiSizeChangeExtKt.dp(55, c161t.itemView.getContext());
                layoutParams.topToTop = R.id.mbs;
                layoutParams.bottomToBottom = R.id.mbs;
                layoutParams.startToStart = R.id.space;
                layoutParams.endToEnd = 0;
            } else {
                layoutParams.topToTop = 0;
                layoutParams.bottomToBottom = R.id.mbs;
                layoutParams.startToStart = R.id.space;
                layoutParams.endToEnd = 0;
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(c161t.d, layoutParams);
            if (poiStruct.spuCount > 0) {
                c161t.e.setVisibility(0);
                c161t.j.setVisibility(8);
                c161t.d.setEnabled(true);
                String string = c161t.itemView.getContext().getString(R.string.__res_0x7f116994, Integer.valueOf(poiStruct.spuCount));
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                if (C161U.LIZ) {
                    if (poiStruct.cpsSpuCount > 0) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append(string);
                        sb.append((char) 183);
                        string = StringBuilderCache.release(sb);
                        c161t.f.setVisibility(0);
                        c161t.f.setText(c161t.itemView.getContext().getString(R.string.__res_0x7f116996, Integer.valueOf(poiStruct.cpsSpuCount)));
                    } else {
                        c161t.f.setVisibility(8);
                    }
                } else if (poiStruct.isCps) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append(string);
                    sb2.append((char) 183);
                    string = StringBuilderCache.release(sb2);
                    c161t.f.setVisibility(0);
                    c161t.f.setText(c161t.itemView.getContext().getString(R.string.__res_0x7f116995));
                } else {
                    c161t.f.setVisibility(8);
                }
                c161t.h.setVisibility(0);
                c161t.h.setImageResource(R.drawable.__res_0x7f084d6d);
                c161t.c.setBackground(ContextCompat.getDrawable(c161t.itemView.getContext(), R.drawable.__res_0x7f084d92));
                c161t.e.setText(string);
            } else {
                c161t.f.setVisibility(8);
                c161t.h.setVisibility(8);
                c161t.e.setVisibility(8);
                c161t.c.setBackground(null);
            }
            DmtTextView dmtTextView6 = c161t.i;
            String str4 = poiStruct.searchTag;
            if (str4 != null && str4.length() != 0) {
                z = false;
            } else {
                z = true;
            }
            if (z) {
                dmtTextView6.setVisibility(8);
            } else {
                try {
                    String strOptString = new JSONObject(poiStruct.searchTag).optString("text");
                    if (strOptString != null && strOptString.length() != 0) {
                        dmtTextView6.setVisibility(0);
                        dmtTextView6.setText(strOptString);
                    } else {
                        dmtTextView6.setVisibility(8);
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.p.sea.sto.poi85", "bi", "java/lang/Exception", ProfileManager.VERSION);
                    dmtTextView6.setVisibility(8);
                }
            }
            String str5 = poiStruct.searchRightConf;
            if (str5 != null && str5.length() != 0) {
                try {
                    String strOptString2 = new JSONObject(poiStruct.searchRightConf).optString("text");
                    if (strOptString2 != null && strOptString2.length() != 0) {
                        if (poiStruct.isCps) {
                            StringBuilder sb3 = StringBuilderCache.get();
                            sb3.append(strOptString2);
                            sb3.append((char) 183);
                            strOptString2 = StringBuilderCache.release(sb3);
                            c161t.f.setVisibility(0);
                            c161t.f.setText(c161t.itemView.getContext().getString(R.string.__res_0x7f116995));
                        } else {
                            c161t.f.setVisibility(8);
                        }
                        c161t.d.setEnabled(true);
                        c161t.j.setVisibility(0);
                        c161t.e.setVisibility(8);
                        c161t.h.setVisibility(0);
                        c161t.h.setImageResource(R.drawable.__res_0x7f084d6e);
                        c161t.c.setBackground(ContextCompat.getDrawable(c161t.itemView.getContext(), R.drawable.__res_0x7f084d92));
                        c161t.j.setText(strOptString2);
                    } else {
                        c161t.j.setVisibility(8);
                        c161t.f.setVisibility(8);
                    }
                } catch (Exception e2) {
                    CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.p.sea.sto.poi85", "bi", "java/lang/Exception", ProfileManager.VERSION);
                    c161t.j.setVisibility(8);
                    c161t.f.setVisibility(8);
                }
            } else {
                c161t.j.setVisibility(8);
            }
        }
        C161Q c161q = this.D;
        if (c161q != null) {
            View itemView = holder.itemView;
            Intrinsics.checkNotNullExpressionValue(itemView, "itemView");
            c161q.LIZ(poiStruct, itemView, this.y, this.A, this.B);
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(c161t.itemView, new ACListenerS6S0300000_4(this, c161t, poiStruct, 87));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(c161t.d, new ACListenerS18S0200000_4(this, poiStruct, 370));
    }
}
