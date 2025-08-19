package X;

import Y.ACListenerS57S0100000_20;
import android.content.Context;
import android.graphics.Rect;
import android.util.DisplayMetrics;
import android.util.TypedValue;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.window.DuxWindowAdaptManager;
import com.bytedance.dux.window.bean.BreakPointClass;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.pad_impl.channel.cinema.section.GridNormalSection;
import com.ss.android.ugc.aweme.pad_impl.channel.cinema.section.appointment.PadChannelAppointmentSection;
import com.ss.android.ugc.aweme.pad_impl.channel.common.data.response.ChannelPageResponse;
import com.ss.android.ugc.aweme.pad_impl.channel.common.section.PadChannelSectionType;
import com.ss.android.ugc.aweme.pad_impl.channel.common.section.base.BasePadChannelSection;
import com.ss.android.ugc.aweme.pad_impl.channel.common.section.base.SectionInteractType;
import com.ss.android.ugc.aweme.pad_impl.channel.common.section.genre.filter.custom_view.PadChannelFilterLayout;
import com.ss.android.ugc.aweme.pad_impl.channel.common.section.genre.multi_row.PadChannelMultiRowGridSection;
import com.ss.android.ugc.aweme.pad_impl.channel.common.section.genre.normal.PadChannelNormalSection;
import com.ss.android.ugc.aweme.pad_impl.channel.game.wrapper.SectionViewHolderWrapperOpt;
import com.ss.android.ugc.aweme.pad_impl.channel.viewmodel.ChannelDataViewModel;
import com.ss.android.ugc.aweme.pad_impl.channel.widget.PadBaseGridLayoutManager;
import com.ss.android.ugc.aweme.pad_impl.channel.widget.PadBaseLinearLayoutManager;
import defpackage.v2;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* renamed from: X.10B4, reason: invalid class name */
/* loaded from: classes33.dex */
public abstract class C10B4 extends C10BA implements C09H8 {
    public final ArrayList<Integer> Q;
    public final C589470MxS R;

    @Override // X.C09H8
    public final boolean LLLLIIL() {
        return false;
    }

    @Override // X.C09H8
    public List<String> getAwemeIdList() {
        return null;
    }

    @Override // X.C09H8
    public final List<String> LJJIZ() {
        ArrayList<C19244910Aq> sectionList;
        C19244910Aq c19244910Aq;
        ArrayList<C19244810Ap> arrayListLIZJ;
        ArrayList arrayList = new ArrayList();
        ChannelPageResponse channelPageResponse = this.A;
        if (channelPageResponse != null && (sectionList = channelPageResponse.getSectionList()) != null && (c19244910Aq = (C19244910Aq) CollectionsKt___CollectionsKt.last((List) sectionList)) != null && (arrayListLIZJ = c19244910Aq.LIZJ()) != null) {
            Iterator<C19244810Ap> it = arrayListLIZJ.iterator();
            while (it.hasNext()) {
                C19244810Ap next = it.next();
                C10CE.LIZ.getClass();
                arrayList.add(C10CE.LIZLLL(next));
            }
        }
        return arrayList;
    }

    @Override // X.C10BA, com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter
    public int getBasicItemCount() {
        ArrayList<C19244910Aq> sectionList;
        ArrayList<C19244810Ap> arrayListLIZJ;
        ChannelPageResponse channelPageResponse = this.A;
        int size = 0;
        if (channelPageResponse == null || (sectionList = channelPageResponse.getSectionList()) == null || sectionList.isEmpty()) {
            return 0;
        }
        if (C10B7.LIZ(((C19244910Aq) CollectionsKt___CollectionsKt.last((List) sectionList)).LJIIJJI()) && (arrayListLIZJ = ((C19244910Aq) CollectionsKt___CollectionsKt.last((List) sectionList)).LIZJ()) != null) {
            size = arrayListLIZJ.size();
        }
        return sectionList.size() + size;
    }

    @Override // X.C10BA
    public final void LLLLZLL(int i) {
        this.E = i;
        LLLLZIL();
    }

    @Override // X.AbstractC1334170kiK, androidx.recyclerview.widget.RecyclerView.Adapter
    public void onAttachedToRecyclerView(RecyclerView recyclerView) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        super.onAttachedToRecyclerView(recyclerView);
        RecyclerView.LayoutManager layoutManager = recyclerView.getLayoutManager();
        if (layoutManager instanceof GridLayoutManager) {
            RecyclerView.ItemDecoration itemDecorationLLLLLZ = LLLLLZ();
            if (itemDecorationLLLLLZ != null) {
                recyclerView.addItemDecoration(itemDecorationLLLLLZ);
            } else {
                itemDecorationLLLLLZ = null;
            }
            this.H = itemDecorationLLLLLZ;
            ((GridLayoutManager) layoutManager).setSpanSizeLookup(new GridLayoutManager.SpanSizeLookup() { // from class: X.10B8
                @Override // androidx.recyclerview.widget.GridLayoutManager.SpanSizeLookup
                public final int getSpanSize(int i) {
                    if (this.LIZ.getItemViewType(i) < 100000) {
                        return this.LIZ.G;
                    }
                    return 1;
                }
            });
        }
    }

    @Override // com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter
    public int getBasicItemViewType(int i) {
        ArrayList<C19244910Aq> sectionList;
        int iLJIIJJI;
        C19244910Aq c19244910Aq;
        ArrayList<C19244810Ap> arrayListLIZJ;
        ArrayList<C19244910Aq> sectionList2;
        C19244910Aq c19244910Aq2;
        int iLJ = 0;
        if (i < 0) {
            return 0;
        }
        ChannelPageResponse channelPageResponse = this.A;
        ArrayList<C19244910Aq> sectionList3 = null;
        if (channelPageResponse != null) {
            sectionList3 = channelPageResponse.getSectionList();
        }
        ChannelPageResponse channelPageResponse2 = this.A;
        if (channelPageResponse2 != null && (sectionList = channelPageResponse2.getSectionList()) != null) {
            int size = sectionList.size();
            if (i < size) {
                ChannelPageResponse channelPageResponse3 = this.A;
                if (channelPageResponse3 != null && (sectionList2 = channelPageResponse3.getSectionList()) != null && (c19244910Aq2 = sectionList2.get(i)) != null) {
                    iLJ = c19244910Aq2.LJIIJJI();
                }
                i = (i * 10000) + iLJ;
                if (!this.Q.contains(Integer.valueOf(i))) {
                    this.x.getRecycledViewPool().setMaxRecycledViews(i, 1);
                }
            } else {
                if (sectionList3 != null && (c19244910Aq = (C19244910Aq) CollectionsKt___CollectionsKt.last((List) sectionList3)) != null) {
                    iLJIIJJI = c19244910Aq.LJIIJJI();
                    int i2 = i - size;
                    if (c19244910Aq != null && (arrayListLIZJ = c19244910Aq.LIZJ()) != null) {
                        if (arrayListLIZJ.size() > i2) {
                            iLJ = arrayListLIZJ.get(i2).LJ();
                        } else {
                            C109X.LIZIZ("BaseGridPageWrapperOptAdapter", "card index out of bounds");
                        }
                    }
                } else {
                    iLJIIJJI = 0;
                }
                return (iLJIIJJI * 100000) + iLJ;
            }
        }
        return i;
    }

    @Override // com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter
    public RecyclerView.ViewHolder onCreateBasicViewHolder(ViewGroup viewGroup, int i) {
        C10CJ c10cj;
        C10CJ c10cj2;
        ViewGroup frameLayout = viewGroup;
        C10CJ c10cj3 = this.F;
        C10CJ c10cj4 = C10CJ.LJIILJJIL;
        if (!Intrinsics.areEqual(c10cj3, c10cj4)) {
            c10cj = this.F;
        } else {
            c10cj = this.v;
        }
        if (i >= 100000) {
            int i2 = i % 100000;
            int i3 = C19245610Ax.LIZ;
            C10CJ c10cj5 = this.F;
            if (frameLayout == null) {
                frameLayout = new FrameLayout(this.z);
            }
            return C19245610Ax.LIZIZ(c10cj, c10cj5, frameLayout, i2, null, this);
        }
        if (!Intrinsics.areEqual(this.F, c10cj4)) {
            c10cj2 = this.F;
        } else {
            c10cj2 = this.v;
        }
        ChannelDataViewModel channelDataViewModel = this.y;
        Context context = this.z;
        String str = this.w;
        FrameLayout frameLayout2 = new FrameLayout(this.z);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(frameLayout2, new ViewGroup.LayoutParams(-1, -1));
        SectionViewHolderWrapperOpt sectionViewHolderWrapperOpt = new SectionViewHolderWrapperOpt(channelDataViewModel, context, c10cj2, str, i, frameLayout2);
        C10CJ fromPage = this.F;
        Intrinsics.checkNotNullParameter(fromPage, "fromPage");
        sectionViewHolderWrapperOpt.l = fromPage;
        C589470MxS c589470MxS = this.R;
        c589470MxS.getClass();
        c589470MxS.LIZ.put(Integer.valueOf(i), sectionViewHolderWrapperOpt);
        return sectionViewHolderWrapperOpt;
    }

    @Override // com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter
    public void onBindBasicViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        ArrayList<C19244910Aq> sectionList;
        C19244810Ap c19244810Ap;
        String title;
        InterfaceC19245210At interfaceC19245210AtLIZ;
        ArrayList<C19244910Aq> sectionList2;
        C19244910Aq c19244910Aq;
        C10CJ c10cj;
        BasePadChannelSection gridNormalSection;
        BasePadChannelSection c109t;
        ChannelPageResponse channelPageResponse = this.A;
        BasePadChannelSection basePadChannelSection = null;
        if (channelPageResponse != null && (sectionList = channelPageResponse.getSectionList()) != null) {
            int offset = 0;
            if (viewHolder instanceof C19246510Bg) {
                C10BO c10bo = (C10BO) viewHolder;
                RecyclerView mRecyclerView = this.x;
                int i2 = this.D;
                int i3 = this.C;
                ChannelPageResponse channelPageResponse2 = this.A;
                if (channelPageResponse2 != null) {
                    offset = channelPageResponse2.getOffset();
                }
                c10bo.getClass();
                Intrinsics.checkNotNullParameter(mRecyclerView, "mRecyclerView");
                if (c10bo.d == i2 && (i3 < 0 || i3 == sectionList.size() - 1)) {
                    return;
                }
                c10bo.d = i2;
                if (i3 > 0 && i3 != sectionList.size() - 1) {
                    View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(null, i3);
                    if (!(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt instanceof BasePadChannelSection) || !(!sectionList.isEmpty())) {
                        return;
                    }
                    ((BasePadChannelSection) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt).LJIIIZ(offset, sectionList.get(i3).LIZJ());
                    return;
                }
                Intrinsics.areEqual((Object) null, C10CJ.LJIILJJIL);
                Iterator<C19244910Aq> it = sectionList.iterator();
                if (it.hasNext()) {
                    it.next().getClass();
                    throw null;
                }
                throw null;
            }
            if (viewHolder instanceof SectionViewHolderWrapperOpt) {
                ChannelPageResponse channelPageResponse3 = this.A;
                if (channelPageResponse3 != null && (sectionList2 = channelPageResponse3.getSectionList()) != null && (c19244910Aq = sectionList2.get(i)) != null) {
                    SectionViewHolderWrapperOpt sectionViewHolderWrapperOpt = (SectionViewHolderWrapperOpt) viewHolder;
                    if (sectionViewHolderWrapperOpt.f11502m == null) {
                        if (!Intrinsics.areEqual(this.F, C10CJ.LJIILJJIL)) {
                            c10cj = this.F;
                        } else {
                            c10cj = this.v;
                        }
                        int i4 = sectionViewHolderWrapperOpt.j % 10000;
                        final Context context = this.z;
                        SectionInteractType.PAD_CHANNEL_HEAD_SLIDE_HORIZONTAL.getValue();
                        Intrinsics.checkNotNullParameter(context, "context");
                        PadChannelSectionType padChannelSectionType = PadChannelSectionType.NORMAL;
                        if (i4 == padChannelSectionType.getType()) {
                            gridNormalSection = new PadChannelNormalSection(context, null, padChannelSectionType);
                            SectionInteractType.PAD_CHANNEL_HEAD_STABLE_NUM.getValue();
                        } else if (i4 == PadChannelSectionType.FILTER.getType()) {
                            gridNormalSection = new BasePadChannelSection(context) { // from class: X.0WGu
                                public final PadChannelSectionType B;
                                public LinkedHashMap<String, ArrayList<String>> C;
                                public final PadChannelFilterLayout D;

                                @Override // com.ss.android.ugc.aweme.pad_impl.channel.common.section.base.BasePadChannelSection
                                public int getResId() {
                                    return R.layout.__res_0x7f0d2046;
                                }

                                @Override // com.ss.android.ugc.aweme.pad_impl.channel.common.section.base.BasePadChannelSection
                                public PadChannelSectionType getSectionType() {
                                    return this.B;
                                }

                                @Override // com.ss.android.ugc.aweme.pad_impl.channel.common.section.base.BasePadChannelSection
                                public final void LIZJ() {
                                    C824460WFt c824460WFt;
                                    PadChannelFilterLayout padChannelFilterLayout = this.D;
                                    if (padChannelFilterLayout != null) {
                                        Iterator<View> it2 = new C824740WGv(padChannelFilterLayout).iterator();
                                        while (true) {
                                            C824750WGw c824750WGw = (C824750WGw) it2;
                                            if (c824750WGw.hasNext()) {
                                                View view = (View) c824750WGw.next();
                                                if ((view instanceof C824460WFt) && (c824460WFt = (C824460WFt) view) != null) {
                                                    DuxWindowAdaptManager.INSTANCE.getClass();
                                                    c824460WFt.setPaddingStartAndEnd(DuxWindowAdaptManager.LJIIIZ().LIZIZ.LIZJ);
                                                }
                                            } else {
                                                return;
                                            }
                                        }
                                    }
                                }

                                /* JADX WARN: Illegal instructions before constructor call */
                                {
                                    PadChannelSectionType sectionType = PadChannelSectionType.FILTER;
                                    Intrinsics.checkNotNullParameter(context, "context");
                                    Intrinsics.checkNotNullParameter(sectionType, "sectionType");
                                    super(context, null, sectionType);
                                    this.B = sectionType;
                                    this.D = (PadChannelFilterLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.st9);
                                }

                                @Override // com.ss.android.ugc.aweme.pad_impl.channel.common.section.base.BasePadChannelSection
                                public void setTopPadding(int i5) {
                                    PadChannelFilterLayout padChannelFilterLayout = this.D;
                                    if (padChannelFilterLayout != null) {
                                        padChannelFilterLayout.setPadding(padChannelFilterLayout.getPaddingLeft(), i5, padChannelFilterLayout.getPaddingRight(), padChannelFilterLayout.getPaddingBottom());
                                    }
                                }

                                @Override // com.ss.android.ugc.aweme.pad_impl.channel.common.section.base.BasePadChannelSection, android.view.View
                                public final boolean onTouchEvent(MotionEvent motionEvent) {
                                    Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
                                    if (boolValueOf != null) {
                                        boolean zBooleanValue = boolValueOf.booleanValue();
                                        try {
                                            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                                                v2.LIZJ(zBooleanValue, motionEvent, this);
                                                return zBooleanValue;
                                            }
                                        } catch (Exception e) {
                                            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pad.cha1.com.sec4.gen6.fi.PadChannelFilterSection", "com_ss_android_ugc_aweme_pad_impl_channel_common_section_genre_filter_PadChannelFilterSection_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
                                        }
                                        return zBooleanValue;
                                    }
                                    throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
                                }

                                private final void setFilterData(ArrayList<C891603Tr> arrayList) {
                                    if (arrayList == null) {
                                        C109X.LIZIZ("FilterHeadSection", "data is null!!");
                                        return;
                                    }
                                    LinkedHashMap<String, ArrayList<String>> linkedHashMap = new LinkedHashMap<>();
                                    Iterator<C891603Tr> it2 = arrayList.iterator();
                                    Intrinsics.checkNotNullExpressionValue(it2, "iterator(...)");
                                    while (it2.hasNext()) {
                                        C891603Tr next = it2.next();
                                        Intrinsics.checkNotNullExpressionValue(next, "next(...)");
                                        C891603Tr c891603Tr = next;
                                        String strLIZ = c891603Tr.LIZ();
                                        if (strLIZ == null) {
                                            strLIZ = "";
                                        }
                                        ArrayList<String> arrayListLIZIZ = c891603Tr.LIZIZ();
                                        if (arrayListLIZIZ == null) {
                                            arrayListLIZIZ = new ArrayList<>();
                                        }
                                        linkedHashMap.put(strLIZ, arrayListLIZIZ);
                                    }
                                    this.C = linkedHashMap;
                                }

                                @Override // com.ss.android.ugc.aweme.pad_impl.channel.common.section.base.BasePadChannelSection
                                public final Object LIZLLL(Continuation<? super Unit> continuation) {
                                    InterfaceC19245210At interfaceC19245210AtLIZ2;
                                    int iRoundToInt;
                                    int iRoundToInt2;
                                    String str;
                                    C411130FxU c411130FxU;
                                    ArrayList<C891603Tr> arrayListLIZ;
                                    C19244510Am mHeaderInfo = getMHeaderInfo();
                                    if (mHeaderInfo != null) {
                                        interfaceC19245210AtLIZ2 = mHeaderInfo.LIZ();
                                    } else {
                                        interfaceC19245210AtLIZ2 = null;
                                    }
                                    if ((interfaceC19245210AtLIZ2 instanceof C411130FxU) && (c411130FxU = (C411130FxU) interfaceC19245210AtLIZ2) != null && (arrayListLIZ = c411130FxU.LIZ()) != null) {
                                        setFilterData(arrayListLIZ);
                                    }
                                    PadChannelFilterLayout padChannelFilterLayout = this.D;
                                    if (padChannelFilterLayout != null) {
                                        padChannelFilterLayout.setPadding(padChannelFilterLayout.getPaddingLeft(), 6, padChannelFilterLayout.getPaddingRight(), UnitUtils.dp2px(12.0d));
                                        if (padChannelFilterLayout.getChildCount() > 0) {
                                            return Unit.INSTANCE;
                                        }
                                        LinkedHashMap<String, ArrayList<String>> linkedHashMap = this.C;
                                        if (linkedHashMap != null) {
                                            C10CJ pageKey = getMPageKey();
                                            C10CJ fromPage = getMFromPage();
                                            String mPageTitle = getMPageTitle();
                                            if (mPageTitle == null) {
                                                mPageTitle = "";
                                            }
                                            Boolean boolBoxBoolean = Boxing.boxBoolean(getEnableLight());
                                            Intrinsics.checkNotNullParameter(pageKey, "pageKey");
                                            Intrinsics.checkNotNullParameter(fromPage, "fromPage");
                                            padChannelFilterLayout.a = pageKey;
                                            padChannelFilterLayout.b = fromPage;
                                            padChannelFilterLayout.c = mPageTitle;
                                            padChannelFilterLayout.e = linkedHashMap;
                                            padChannelFilterLayout.d = boolBoxBoolean;
                                            for (String str2 : linkedHashMap.keySet()) {
                                                LinkedHashMap<String, String> linkedHashMap2 = padChannelFilterLayout.f;
                                                ArrayList<String> arrayList = linkedHashMap.get(str2);
                                                if (arrayList == null || (str = arrayList.get(0)) == null) {
                                                    str = "";
                                                }
                                                linkedHashMap2.put(str2, str);
                                            }
                                            Map<String, ? extends ArrayList<String>> map = padChannelFilterLayout.e;
                                            if (map != null) {
                                                for (String key : map.keySet()) {
                                                    Context context2 = padChannelFilterLayout.getContext();
                                                    Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
                                                    C824460WFt c824460WFt = new C824460WFt(context2);
                                                    ArrayList<String> arrayList2 = map.get(key);
                                                    if (arrayList2 != null) {
                                                        C10CJ c10cj2 = padChannelFilterLayout.a;
                                                        C10CJ c10cj3 = padChannelFilterLayout.b;
                                                        String str3 = padChannelFilterLayout.c;
                                                        Function2<String, String, Unit> action = padChannelFilterLayout.g;
                                                        Boolean bool = padChannelFilterLayout.d;
                                                        Intrinsics.checkNotNullParameter(key, "key");
                                                        Intrinsics.checkNotNullParameter(action, "action");
                                                        C824450WFs c824450WFs = c824460WFt.a;
                                                        c824450WFs.getClass();
                                                        c824450WFs.a = c10cj2;
                                                        c824450WFs.b = c10cj3;
                                                        c824450WFs.c = str3;
                                                        c824450WFs.d = key;
                                                        c824450WFs.e = arrayList2;
                                                        c824450WFs.f = bool;
                                                        c824450WFs.i = action;
                                                        ArrayList<String> arrayList3 = c824450WFs.e;
                                                        if (arrayList3 != null) {
                                                            Iterator<String> it2 = arrayList3.iterator();
                                                            Intrinsics.checkNotNullExpressionValue(it2, "iterator(...)");
                                                            while (it2.hasNext()) {
                                                                String next = it2.next();
                                                                Intrinsics.checkNotNullExpressionValue(next, "next(...)");
                                                                String str4 = next;
                                                                Context context3 = c824450WFs.getContext();
                                                                Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
                                                                C347180DcX c347180DcX = new C347180DcX(context3, null, 0);
                                                                if (c824450WFs.k) {
                                                                    c824450WFs.k = false;
                                                                    c347180DcX.setSelected(true);
                                                                    c824450WFs.h = c347180DcX;
                                                                    C10CF.LJII(c824450WFs.a, c824450WFs.b, c824450WFs.c, str4);
                                                                }
                                                                if (Intrinsics.areEqual(c824450WFs.f, Boolean.FALSE) || Intrinsics.areEqual(c824450WFs.b, C10CJ.LJIIJ)) {
                                                                    c347180DcX.setAlwaysDark(true);
                                                                }
                                                                c347180DcX.setText(str4);
                                                                c824450WFs.g.add(c347180DcX);
                                                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(c347180DcX, new ACListenerS57S0100000_20(c824450WFs, 135));
                                                            }
                                                        }
                                                        Iterator<C347180DcX> it3 = c824450WFs.g.iterator();
                                                        int i5 = 0;
                                                        while (it3.hasNext()) {
                                                            C347180DcX next2 = it3.next();
                                                            int i6 = i5 + 1;
                                                            if (i5 < 0) {
                                                                CollectionsKt__CollectionsKt.throwIndexOverflow();
                                                            }
                                                            C347180DcX c347180DcX2 = next2;
                                                            LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2);
                                                            if (i5 == 0) {
                                                                iRoundToInt = 0;
                                                            } else {
                                                                iRoundToInt = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 4, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                                                            }
                                                            if (i5 == c824450WFs.g.size() - 1) {
                                                                iRoundToInt2 = 0;
                                                            } else {
                                                                iRoundToInt2 = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 4, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                                                            }
                                                            layoutParams.setMargins(iRoundToInt, 0, iRoundToInt2, 0);
                                                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(c347180DcX2, layoutParams);
                                                            i5 = i6;
                                                        }
                                                        Iterator<C347180DcX> it4 = c824450WFs.g.iterator();
                                                        Intrinsics.checkNotNullExpressionValue(it4, "iterator(...)");
                                                        while (it4.hasNext()) {
                                                            C347180DcX next3 = it4.next();
                                                            Intrinsics.checkNotNullExpressionValue(next3, "next(...)");
                                                            c824450WFs.addView(next3);
                                                        }
                                                        c824460WFt.addView(c824460WFt.a);
                                                    }
                                                    padChannelFilterLayout.addView(c824460WFt);
                                                }
                                            }
                                        }
                                    }
                                    Object objLIZLLL = super.LIZLLL(continuation);
                                    if (objLIZLLL == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                                        return objLIZLLL;
                                    }
                                    return Unit.INSTANCE;
                                }
                            };
                        } else if (i4 != PadChannelSectionType.HIGHLIGHT_FEED.getType() && i4 != PadChannelSectionType.FEED.getType()) {
                            if (i4 == PadChannelSectionType.VAJRA.getType()) {
                                gridNormalSection = new BasePadChannelSection(context) { // from class: X.10A7
                                    public final PadChannelSectionType B;
                                    public C2253108lS C;
                                    public RecyclerView D;

                                    @Override // com.ss.android.ugc.aweme.pad_impl.channel.common.section.base.BasePadChannelSection
                                    public int getResId() {
                                        return R.layout.__res_0x7f0d2057;
                                    }

                                    @Override // com.ss.android.ugc.aweme.pad_impl.channel.common.section.base.BasePadChannelSection
                                    public PadChannelSectionType getSectionType() {
                                        return this.B;
                                    }

                                    /* JADX WARN: Multi-variable type inference failed */
                                    /* JADX WARN: Type inference failed for: r2v1, types: [X.08lS, androidx.recyclerview.widget.RecyclerView$ItemDecoration] */
                                    @Override // com.ss.android.ugc.aweme.pad_impl.channel.common.section.base.BasePadChannelSection
                                    public final void LIZJ() {
                                        C109A c109aLJ;
                                        SectionInteractType sectionInteractType;
                                        int size;
                                        C109A c109aLJ2;
                                        C10AE c10ae;
                                        C2253108lS c2253108lS;
                                        int i5;
                                        GridLayoutManager gridLayoutManager;
                                        C10AE c10ae2;
                                        C2253108lS c2253108lS2;
                                        C109A c109aLIZ;
                                        C815570VsG c815570VsG;
                                        C815570VsG c815570VsG2;
                                        RecyclerView recyclerView = this.D;
                                        if (recyclerView != 0) {
                                            C1214150hak.LJIIIIZZ(recyclerView, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 12, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
                                        }
                                        DuxWindowAdaptManager.INSTANCE.getClass();
                                        BreakPointClass windowSize = DuxWindowAdaptManager.LJIIIZ();
                                        List<C10CJ> list = C10CH.LIZ;
                                        if (!C10CH.LIZJ(getMPageKey())) {
                                            c109aLJ = C815590VsI.LIZ(windowSize);
                                        } else {
                                            c109aLJ = C192407109a.LJ(windowSize);
                                        }
                                        if (recyclerView != 0) {
                                            int i6 = C0UNO.LIZ[c109aLJ.LIZ.ordinal()];
                                            if (i6 != 1) {
                                                if (i6 == 2) {
                                                    sectionInteractType = SectionInteractType.PAD_CHANNEL_HEAD_STABLE_NUM;
                                                } else {
                                                    throw new NoWhenBranchMatchedException();
                                                }
                                            } else {
                                                sectionInteractType = SectionInteractType.PAD_CHANNEL_HEAD_SLIDE_HORIZONTAL;
                                            }
                                            ArrayList<C19244810Ap> mCardList = getMCardList();
                                            if (mCardList != null) {
                                                size = mCardList.size();
                                            } else {
                                                size = 0;
                                            }
                                            if (size >= c109aLJ.LIZLLL) {
                                                sectionInteractType = SectionInteractType.PAD_CHANNEL_HEAD_SLIDE_HORIZONTAL;
                                            }
                                            C815590VsI.LIZ = size;
                                            C192407109a.LIZ = size;
                                            int i7 = C0UNO.LIZIZ[sectionInteractType.ordinal()];
                                            if (i7 != 1) {
                                                if (i7 == 2) {
                                                    if (C10CH.LIZJ(getMPageKey())) {
                                                        Intrinsics.checkNotNullParameter(windowSize, "windowSize");
                                                        int i8 = c109aLJ.LIZLLL;
                                                        int i9 = C192407109a.LIZ;
                                                        if (i8 > i9) {
                                                            C815570VsG c815570VsG3 = c109aLJ.LJ;
                                                            if (c815570VsG3 != null) {
                                                                c815570VsG2 = new C815570VsG(i9, c815570VsG3.LIZIZ, c815570VsG3.LIZJ);
                                                            } else {
                                                                c815570VsG2 = null;
                                                            }
                                                            c109aLIZ = C109A.LIZ(c109aLJ, c815570VsG2);
                                                        } else {
                                                            c109aLIZ = c109aLJ;
                                                        }
                                                        if ((Intrinsics.areEqual(windowSize, BreakPointClass.LJIIJ) || Intrinsics.areEqual(windowSize, BreakPointClass.LJIIJJI)) && C192407109a.LIZ > 9) {
                                                            C815570VsG c815570VsG4 = c109aLIZ.LJ;
                                                            if (c815570VsG4 != null) {
                                                                c815570VsG = new C815570VsG(c815570VsG4.LIZ, c815570VsG4.LIZIZ, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 0, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
                                                            } else {
                                                                c815570VsG = null;
                                                            }
                                                            c109aLIZ = C109A.LIZ(c109aLIZ, c815570VsG);
                                                        }
                                                        C192407109a.LIZIZ = c109aLIZ;
                                                    }
                                                    int i10 = DuxWindowAdaptManager.LJIIIZ().LIZIZ.LIZJ;
                                                    C815570VsG c815570VsG5 = c109aLJ.LJ;
                                                    if (c815570VsG5 != null) {
                                                        i5 = c815570VsG5.LIZJ;
                                                    } else {
                                                        i5 = 0;
                                                    }
                                                    int i11 = i10 + i5;
                                                    recyclerView.setPadding(i11, recyclerView.getPaddingTop(), i11, recyclerView.getPaddingBottom());
                                                    RecyclerView recyclerView2 = this.D;
                                                    if (recyclerView2 != null && (c2253108lS2 = this.C) != null) {
                                                        recyclerView2.removeItemDecoration(c2253108lS2);
                                                    }
                                                    if (!(recyclerView.getLayoutManager() instanceof PadBaseGridLayoutManager)) {
                                                        String str = getMPageKey().LIZ;
                                                        Context context2 = recyclerView.getContext();
                                                        Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
                                                        recyclerView.setLayoutManager(new PadBaseGridLayoutManager(context2, Math.max(size, 1), false, str));
                                                        RecyclerView.Adapter adapter = recyclerView.getAdapter();
                                                        if ((adapter instanceof C10AE) && (c10ae2 = (C10AE) adapter) != null) {
                                                            c10ae2.b = sectionInteractType;
                                                        }
                                                    } else {
                                                        RecyclerView.LayoutManager layoutManager = recyclerView.getLayoutManager();
                                                        if ((layoutManager instanceof PadBaseGridLayoutManager) && (gridLayoutManager = (GridLayoutManager) layoutManager) != null && gridLayoutManager.getSpanCount() != size) {
                                                            gridLayoutManager.setSpanCount(Math.max(size, 1));
                                                        }
                                                    }
                                                }
                                            } else {
                                                recyclerView.setPadding(0, recyclerView.getPaddingTop(), 0, recyclerView.getPaddingBottom());
                                                if (!(recyclerView.getLayoutManager() instanceof PadBaseLinearLayoutManager)) {
                                                    RecyclerView recyclerView3 = this.D;
                                                    if (recyclerView3 != null && (c2253108lS = this.C) != null) {
                                                        recyclerView3.removeItemDecoration(c2253108lS);
                                                    }
                                                    BreakPointClass breakPointClassLJIIIZ = DuxWindowAdaptManager.LJIIIZ();
                                                    if (!C10CH.LIZJ(getMPageKey())) {
                                                        c109aLJ2 = C815590VsI.LIZ(breakPointClassLJIIIZ);
                                                    } else {
                                                        c109aLJ2 = C192407109a.LJ(breakPointClassLJIIIZ);
                                                    }
                                                    ?? r2 = new RecyclerView.ItemDecoration(breakPointClassLJIIIZ.LIZIZ.LIZJ, c109aLJ2.LIZIZ) { // from class: X.08lS
                                                        public final int a;
                                                        public final int b;

                                                        {
                                                            this.a = i;
                                                            this.b = i;
                                                        }

                                                        @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
                                                        public final void getItemOffsets(Rect outRect, View view, RecyclerView parent, RecyclerView.State state) {
                                                            boolean z;
                                                            int i12;
                                                            Intrinsics.checkNotNullParameter(outRect, "outRect");
                                                            Intrinsics.checkNotNullParameter(view, "view");
                                                            Intrinsics.checkNotNullParameter(parent, "parent");
                                                            Intrinsics.checkNotNullParameter(state, "state");
                                                            int childAdapterPosition = parent.getChildAdapterPosition(view);
                                                            if (childAdapterPosition < 0) {
                                                                return;
                                                            }
                                                            boolean z2 = true;
                                                            if (childAdapterPosition == 0) {
                                                                z = true;
                                                            } else {
                                                                z = false;
                                                            }
                                                            RecyclerView.Adapter adapter2 = parent.getAdapter();
                                                            if (adapter2 == null || childAdapterPosition != adapter2.getItemCount() - 1) {
                                                                z2 = false;
                                                            }
                                                            if (z) {
                                                                i12 = this.a;
                                                            } else {
                                                                i12 = this.b;
                                                            }
                                                            outRect.left = i12;
                                                            if (z2) {
                                                                outRect.right = this.a;
                                                            }
                                                        }
                                                    };
                                                    this.C = r2;
                                                    recyclerView.addItemDecoration(r2);
                                                    String str2 = getMPageKey().LIZ;
                                                    Context context3 = recyclerView.getContext();
                                                    Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
                                                    recyclerView.setLayoutManager(new PadBaseLinearLayoutManager(context3, false, str2));
                                                    RecyclerView.Adapter adapter2 = recyclerView.getAdapter();
                                                    if ((adapter2 instanceof C10AE) && (c10ae = (C10AE) adapter2) != null) {
                                                        c10ae.b = sectionInteractType;
                                                    }
                                                }
                                            }
                                            C10AE c10ae3 = new C10AE(null);
                                            c10ae3.LLLII(getMSectionName());
                                            c10ae3.LLL(getMFromPage());
                                            c10ae3.LLF(getMPageKey());
                                            c10ae3.LJLLJ(getMSectionType());
                                            c10ae3.b = sectionInteractType;
                                            c10ae3.j = this.w;
                                            c10ae3.LLLJ(-1, getMCardList());
                                            recyclerView.setAdapter(c10ae3);
                                        }
                                    }

                                    /* JADX WARN: Illegal instructions before constructor call */
                                    {
                                        PadChannelSectionType sectionType = PadChannelSectionType.VAJRA;
                                        Intrinsics.checkNotNullParameter(context, "context");
                                        Intrinsics.checkNotNullParameter(sectionType, "sectionType");
                                        super(context, null, sectionType);
                                        this.B = sectionType;
                                    }

                                    @Override // com.ss.android.ugc.aweme.pad_impl.channel.common.section.base.BasePadChannelSection
                                    public final Object LIZLLL(Continuation<? super Unit> continuation) {
                                        this.D = (RecyclerView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.sux);
                                        Object objLIZLLL = super.LIZLLL(continuation);
                                        if (objLIZLLL == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                                            return objLIZLLL;
                                        }
                                        return Unit.INSTANCE;
                                    }

                                    @Override // com.ss.android.ugc.aweme.pad_impl.channel.common.section.base.BasePadChannelSection
                                    public final void LJIIIIZZ(BreakPointClass windowSizeClass) {
                                        RecyclerView.Adapter adapter;
                                        Intrinsics.checkNotNullParameter(windowSizeClass, "windowSizeClass");
                                        LIZJ();
                                        RecyclerView recyclerView = this.D;
                                        if (recyclerView != null && (adapter = recyclerView.getAdapter()) != null) {
                                            adapter.notifyDataSetChanged();
                                        }
                                    }

                                    @Override // com.ss.android.ugc.aweme.pad_impl.channel.common.section.base.BasePadChannelSection
                                    public void setTopPadding(int i5) {
                                        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.sux);
                                        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                                            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setPadding(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getPaddingLeft(), i5, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getPaddingRight(), viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getPaddingBottom());
                                        }
                                    }

                                    @Override // com.ss.android.ugc.aweme.pad_impl.channel.common.section.base.BasePadChannelSection, android.view.View
                                    public final boolean onTouchEvent(MotionEvent motionEvent) {
                                        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
                                        if (boolValueOf != null) {
                                            boolean zBooleanValue = boolValueOf.booleanValue();
                                            try {
                                                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                                                    v2.LIZJ(zBooleanValue, motionEvent, this);
                                                    return zBooleanValue;
                                                }
                                            } catch (Exception e) {
                                                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pad.cha1.com.sec4.gen6.vajra.PadChannelVajraSection", "com_ss_android_ugc_aweme_pad_impl_channel_common_section_genre_vajra_PadChannelVajraSection_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
                                            }
                                            return zBooleanValue;
                                        }
                                        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
                                    }
                                };
                            } else {
                                final PadChannelSectionType padChannelSectionType2 = PadChannelSectionType.HISTORY;
                                if (i4 == padChannelSectionType2.getType()) {
                                    c109t = new PadChannelNormalSection(context, padChannelSectionType2) { // from class: X.0QSJ
                                        public final PadChannelSectionType N;

                                        @Override // com.ss.android.ugc.aweme.pad_impl.channel.common.section.genre.normal.PadChannelNormalSection, com.ss.android.ugc.aweme.pad_impl.channel.common.section.base.BasePadChannelSection
                                        public PadChannelSectionType getSectionType() {
                                            return this.N;
                                        }

                                        @Override // com.ss.android.ugc.aweme.pad_impl.channel.common.section.genre.normal.PadChannelNormalSection, com.ss.android.ugc.aweme.pad_impl.channel.common.section.base.BasePadChannelSection, android.view.View
                                        public final boolean onTouchEvent(MotionEvent motionEvent) {
                                            Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
                                            if (boolValueOf != null) {
                                                boolean zBooleanValue = boolValueOf.booleanValue();
                                                try {
                                                    if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                                                        v2.LIZJ(zBooleanValue, motionEvent, this);
                                                        return zBooleanValue;
                                                    }
                                                } catch (Exception e) {
                                                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pad.cha1.com.sec4.gen6.hi.PadChannelHistorySection", "com_ss_android_ugc_aweme_pad_impl_channel_common_section_genre_history_PadChannelHistorySection_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
                                                }
                                                return zBooleanValue;
                                            }
                                            throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
                                        }

                                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                        {
                                            super(context, null, padChannelSectionType2);
                                            Intrinsics.checkNotNullParameter(context, "context");
                                            Intrinsics.checkNotNullParameter(padChannelSectionType2, "sectionType");
                                            this.N = padChannelSectionType2;
                                        }
                                    };
                                    C10CE.LIZ.getClass();
                                    if (!C10CE.LJ && !Intrinsics.areEqual(c10cj, C10CJ.LJIIJ)) {
                                        c109t.setVisibility(8);
                                    }
                                } else {
                                    PadChannelSectionType padChannelSectionType3 = PadChannelSectionType.MULTI_ROW;
                                    if (i4 == padChannelSectionType3.getType()) {
                                        c109t = new PadChannelMultiRowGridSection(context, null, padChannelSectionType3);
                                    } else {
                                        PadChannelSectionType padChannelSectionType4 = PadChannelSectionType.BANNER;
                                        if (i4 == padChannelSectionType4.getType()) {
                                            C10CE.LIZ.getClass();
                                            c109t = new C19248210Bx(context, padChannelSectionType4);
                                        } else {
                                            PadChannelSectionType padChannelSectionType5 = PadChannelSectionType.RADIUS_BANNER;
                                            if (i4 == padChannelSectionType5.getType()) {
                                                c109t = new C19248210Bx(context, padChannelSectionType5);
                                            } else {
                                                PadChannelSectionType padChannelSectionType6 = PadChannelSectionType.THREE_BANNER;
                                                if (i4 == padChannelSectionType6.getType()) {
                                                    C10CE.LIZ.getClass();
                                                    c109t = new C19248210Bx(context, padChannelSectionType6);
                                                } else if (i4 == PadChannelSectionType.APPOINTMENT.getType()) {
                                                    gridNormalSection = new PadChannelAppointmentSection(context);
                                                } else if (i4 == PadChannelSectionType.GRID_THREE_COLUMN.getType()) {
                                                    gridNormalSection = new PadChannelMultiRowGridSection(context) { // from class: X.109U

                                                        /* renamed from: J, reason: collision with root package name */
                                                        public final PadChannelSectionType f3875J;

                                                        @Override // com.ss.android.ugc.aweme.pad_impl.channel.common.section.genre.multi_row.PadChannelMultiRowGridSection, com.ss.android.ugc.aweme.pad_impl.channel.common.section.base.BasePadChannelSection
                                                        public PadChannelSectionType getSectionType() {
                                                            return this.f3875J;
                                                        }

                                                        @Override // com.ss.android.ugc.aweme.pad_impl.channel.common.section.genre.multi_row.PadChannelMultiRowGridSection
                                                        public final C109M LJIILIIL(BreakPointClass windowSizeClass) {
                                                            Intrinsics.checkNotNullParameter(windowSizeClass, "windowSizeClass");
                                                            return C192408109b.LIZ(windowSizeClass);
                                                        }

                                                        /* JADX WARN: Illegal instructions before constructor call */
                                                        {
                                                            PadChannelSectionType sectionType = PadChannelSectionType.GRID_THREE_COLUMN;
                                                            Intrinsics.checkNotNullParameter(context, "context");
                                                            Intrinsics.checkNotNullParameter(sectionType, "sectionType");
                                                            super(context, null, sectionType);
                                                            this.f3875J = sectionType;
                                                        }

                                                        @Override // com.ss.android.ugc.aweme.pad_impl.channel.common.section.genre.multi_row.PadChannelMultiRowGridSection, com.ss.android.ugc.aweme.pad_impl.channel.common.section.base.BasePadChannelSection, android.view.View
                                                        public final boolean onTouchEvent(MotionEvent motionEvent) {
                                                            Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
                                                            if (boolValueOf != null) {
                                                                boolean zBooleanValue = boolValueOf.booleanValue();
                                                                try {
                                                                    if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                                                                        v2.LIZJ(zBooleanValue, motionEvent, this);
                                                                        return zBooleanValue;
                                                                    }
                                                                } catch (Exception e) {
                                                                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pad.cha1.chi.sec4.three_column.PadChannelGridThreeColumnSection", "com_ss_android_ugc_aweme_pad_impl_channel_child_section_three_column_PadChannelGridThreeColumnSection_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
                                                                }
                                                                return zBooleanValue;
                                                            }
                                                            throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
                                                        }

                                                        @Override // com.ss.android.ugc.aweme.pad_impl.channel.common.section.genre.multi_row.PadChannelMultiRowGridSection
                                                        public void setMoreHeaderFunc(View container) {
                                                            Intrinsics.checkNotNullParameter(container, "container");
                                                            List<C10CJ> list = C10CH.LIZ;
                                                            if (C10CH.LIZIZ(getMPageKey(), getMFromPage())) {
                                                                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(container, R.id.suq);
                                                                if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                                                                    C1214150hak.LJII(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, 0);
                                                                    ViewGroup.LayoutParams layoutParams = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getLayoutParams();
                                                                    layoutParams.height = -2;
                                                                    layoutParams.width = -2;
                                                                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, layoutParams);
                                                                }
                                                                TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(container, R.id.sus);
                                                                if (textView != null) {
                                                                    textView.setTextSize(17.0f);
                                                                }
                                                            }
                                                            super.setMoreHeaderFunc(container);
                                                        }
                                                    };
                                                } else {
                                                    PadChannelSectionType padChannelSectionType7 = PadChannelSectionType.GRID_FOUR_COLUMN;
                                                    if (i4 == padChannelSectionType7.getType()) {
                                                        c109t = new C109T(context, null, padChannelSectionType7);
                                                    } else if (i4 == PadChannelSectionType.GRID_FOUR_SINGLE_LINE_COLUMN.getType()) {
                                                        gridNormalSection = new C109T(context) { // from class: X.109R
                                                            public final PadChannelSectionType K;

                                                            @Override // X.C109T, com.ss.android.ugc.aweme.pad_impl.channel.common.section.genre.multi_row.PadChannelMultiRowGridSection, com.ss.android.ugc.aweme.pad_impl.channel.common.section.base.BasePadChannelSection
                                                            public PadChannelSectionType getSectionType() {
                                                                return this.K;
                                                            }

                                                            @Override // X.C109T, com.ss.android.ugc.aweme.pad_impl.channel.common.section.genre.multi_row.PadChannelMultiRowGridSection
                                                            public final C109M LJIILIIL(BreakPointClass windowSizeClass) {
                                                                Intrinsics.checkNotNullParameter(windowSizeClass, "windowSizeClass");
                                                                return C109Z.LIZIZ(windowSizeClass);
                                                            }

                                                            /* JADX WARN: Illegal instructions before constructor call */
                                                            {
                                                                PadChannelSectionType sectionType = PadChannelSectionType.GRID_FOUR_COLUMN;
                                                                Intrinsics.checkNotNullParameter(context, "context");
                                                                Intrinsics.checkNotNullParameter(sectionType, "sectionType");
                                                                super(context, null, sectionType);
                                                                this.K = sectionType;
                                                            }

                                                            @Override // X.C109T, com.ss.android.ugc.aweme.pad_impl.channel.common.section.genre.multi_row.PadChannelMultiRowGridSection, com.ss.android.ugc.aweme.pad_impl.channel.common.section.base.BasePadChannelSection, android.view.View
                                                            public final boolean onTouchEvent(MotionEvent motionEvent) {
                                                                Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
                                                                if (boolValueOf != null) {
                                                                    boolean zBooleanValue = boolValueOf.booleanValue();
                                                                    try {
                                                                        if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                                                                            v2.LIZJ(zBooleanValue, motionEvent, this);
                                                                            return zBooleanValue;
                                                                        }
                                                                    } catch (Exception e) {
                                                                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pad.cha1.chi.sec4.four_column.PadChannelGridFourColumnSingleLineSection", "com_ss_android_ugc_aweme_pad_impl_channel_child_section_four_column_PadChannelGridFourColumnSingleLineSection_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
                                                                    }
                                                                    return zBooleanValue;
                                                                }
                                                                throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
                                                            }
                                                        };
                                                    } else if (i4 == PadChannelSectionType.GRID_MINI_GAME.getType()) {
                                                        gridNormalSection = new PadChannelMultiRowGridSection(context) { // from class: X.109S

                                                            /* renamed from: J, reason: collision with root package name */
                                                            public final PadChannelSectionType f3873J;

                                                            @Override // com.ss.android.ugc.aweme.pad_impl.channel.common.section.genre.multi_row.PadChannelMultiRowGridSection, com.ss.android.ugc.aweme.pad_impl.channel.common.section.base.BasePadChannelSection
                                                            public PadChannelSectionType getSectionType() {
                                                                return this.f3873J;
                                                            }

                                                            @Override // com.ss.android.ugc.aweme.pad_impl.channel.common.section.genre.multi_row.PadChannelMultiRowGridSection
                                                            public final C109M LJIILIIL(BreakPointClass windowSizeClass) {
                                                                Intrinsics.checkNotNullParameter(windowSizeClass, "windowSizeClass");
                                                                return C192409109c.LIZ(windowSizeClass);
                                                            }

                                                            /* JADX WARN: Illegal instructions before constructor call */
                                                            {
                                                                PadChannelSectionType sectionType = PadChannelSectionType.GRID_MINI_GAME;
                                                                Intrinsics.checkNotNullParameter(context, "context");
                                                                Intrinsics.checkNotNullParameter(sectionType, "sectionType");
                                                                super(context, null, sectionType);
                                                                this.f3873J = sectionType;
                                                            }

                                                            @Override // com.ss.android.ugc.aweme.pad_impl.channel.common.section.genre.multi_row.PadChannelMultiRowGridSection, com.ss.android.ugc.aweme.pad_impl.channel.common.section.base.BasePadChannelSection, android.view.View
                                                            public final boolean onTouchEvent(MotionEvent motionEvent) {
                                                                Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
                                                                if (boolValueOf != null) {
                                                                    boolean zBooleanValue = boolValueOf.booleanValue();
                                                                    try {
                                                                        if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                                                                            v2.LIZJ(zBooleanValue, motionEvent, this);
                                                                            return zBooleanValue;
                                                                        }
                                                                    } catch (Exception e) {
                                                                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pad.cha1.gam.sec4.PadChannelGridMiniGameSection", "com_ss_android_ugc_aweme_pad_impl_channel_game_section_PadChannelGridMiniGameSection_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
                                                                    }
                                                                    return zBooleanValue;
                                                                }
                                                                throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
                                                            }
                                                        };
                                                    } else if (i4 == PadChannelSectionType.GRID_NORMAL_SECTION.getType()) {
                                                        gridNormalSection = new GridNormalSection(context, null);
                                                    } else {
                                                        StringBuilder sb = StringBuilderCache.get();
                                                        sb.append("unkown section type:");
                                                        sb.append(i4);
                                                        C109X.LIZIZ("PadChannelSectionFactory", StringBuilderCache.release(sb));
                                                        Intrinsics.checkNotNull(basePadChannelSection);
                                                        sectionViewHolderWrapperOpt.m2(basePadChannelSection);
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                                basePadChannelSection = c109t;
                                Intrinsics.checkNotNull(basePadChannelSection);
                                sectionViewHolderWrapperOpt.m2(basePadChannelSection);
                            }
                        } else {
                            C10CE.LIZ.getClass();
                            final PadChannelSectionType padChannelSectionTypeLJIIIIZZ = C10CE.LJIIIIZZ(i4);
                            gridNormalSection = new BasePadChannelSection(context, padChannelSectionTypeLJIIIIZZ) { // from class: X.0WHC
                                public final PadChannelSectionType B;
                                public final DmtTextView C;
                                public final ConstraintLayout D;

                                @Override // com.ss.android.ugc.aweme.pad_impl.channel.common.section.base.BasePadChannelSection
                                public int getResId() {
                                    return R.layout.__res_0x7f0d2044;
                                }

                                @Override // com.ss.android.ugc.aweme.pad_impl.channel.common.section.base.BasePadChannelSection
                                public PadChannelSectionType getSectionType() {
                                    return this.B;
                                }

                                @Override // com.ss.android.ugc.aweme.pad_impl.channel.common.section.base.BasePadChannelSection
                                public final void LIZJ() {
                                    float f;
                                    DisplayMetrics displayMetrics;
                                    DuxWindowAdaptManager.INSTANCE.getClass();
                                    BreakPointClass breakPointClassLJIIIZ = DuxWindowAdaptManager.LJIIIZ();
                                    int i5 = breakPointClassLJIIIZ.LIZIZ.LIZJ;
                                    ConstraintLayout constraintLayout = this.D;
                                    if (constraintLayout != null) {
                                        float f2 = 16;
                                        int iRoundToInt = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                                        List<C10CJ> list = C10CH.LIZ;
                                        if (C10CH.LIZJ(getMPageKey())) {
                                            f2 = 12;
                                            displayMetrics = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics();
                                        } else {
                                            displayMetrics = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics();
                                        }
                                        constraintLayout.setPadding(i5, iRoundToInt, i5, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f2, displayMetrics)));
                                    }
                                    DmtTextView dmtTextView = this.C;
                                    if (dmtTextView != null) {
                                        List<C10CJ> list2 = C10CH.LIZ;
                                        if (!C10CH.LIZJ(getMPageKey())) {
                                            f = C192411109e.LIZ(breakPointClassLJIIIZ).LIZ;
                                        } else {
                                            f = C192407109a.LIZLLL(breakPointClassLJIIIZ).LIZ;
                                        }
                                        dmtTextView.setTextSize(f);
                                    }
                                }

                                @Override // com.ss.android.ugc.aweme.pad_impl.channel.common.section.base.BasePadChannelSection
                                public void setTopPadding(int i5) {
                                    View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.st7);
                                    if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                                        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setPadding(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getPaddingLeft(), i5, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getPaddingRight(), viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getPaddingBottom());
                                    }
                                }

                                @Override // com.ss.android.ugc.aweme.pad_impl.channel.common.section.base.BasePadChannelSection
                                public final Object LIZLLL(Continuation<? super Unit> continuation) {
                                    DmtTextView dmtTextView;
                                    DmtTextView dmtTextView2 = this.C;
                                    if (dmtTextView2 != null) {
                                        dmtTextView2.setText(getMSectionName());
                                    }
                                    List<C10CJ> list = C10CH.LIZ;
                                    if (C10CH.LIZJ(getMPageKey()) && (dmtTextView = this.C) != null) {
                                        dmtTextView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getContext(), getColorConfig().LIZ));
                                    }
                                    Object objLIZLLL = super.LIZLLL(continuation);
                                    if (objLIZLLL == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                                        return objLIZLLL;
                                    }
                                    return Unit.INSTANCE;
                                }

                                @Override // com.ss.android.ugc.aweme.pad_impl.channel.common.section.base.BasePadChannelSection, android.view.View
                                public final boolean onTouchEvent(MotionEvent motionEvent) {
                                    Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
                                    if (boolValueOf != null) {
                                        boolean zBooleanValue = boolValueOf.booleanValue();
                                        try {
                                            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                                                v2.LIZJ(zBooleanValue, motionEvent, this);
                                                return zBooleanValue;
                                            }
                                        } catch (Exception e) {
                                            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pad.cha1.com.sec4.gen6.f.PadChannelFeedTitleSection", "com_ss_android_ugc_aweme_pad_impl_channel_common_section_genre_feed_PadChannelFeedTitleSection_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
                                        }
                                        return zBooleanValue;
                                    }
                                    throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
                                }

                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(context, null, padChannelSectionTypeLJIIIIZZ);
                                    Intrinsics.checkNotNullParameter(context, "context");
                                    Intrinsics.checkNotNullParameter(padChannelSectionTypeLJIIIIZZ, "sectionType");
                                    this.B = padChannelSectionTypeLJIIIIZZ;
                                    this.C = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.sut);
                                    this.D = (ConstraintLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.st_);
                                }
                            };
                        }
                        basePadChannelSection = gridNormalSection;
                        Intrinsics.checkNotNull(basePadChannelSection);
                        sectionViewHolderWrapperOpt.m2(basePadChannelSection);
                    }
                    RecyclerView recyclerView = this.x;
                    int i5 = this.D;
                    int i6 = this.C;
                    ChannelPageResponse channelPageResponse4 = this.A;
                    if (channelPageResponse4 != null) {
                        offset = channelPageResponse4.getOffset();
                    }
                    sectionViewHolderWrapperOpt.l2(recyclerView, c19244910Aq, i, i5, i6, offset);
                    return;
                }
                return;
            }
            if (!(viewHolder instanceof AbstractC19245310Au)) {
                return;
            }
            C19244910Aq c19244910Aq2 = (C19244910Aq) CollectionsKt___CollectionsKt.last((List) sectionList);
            if (C10B7.LIZ(c19244910Aq2.LJIIJJI())) {
                ArrayList<C19244810Ap> arrayListLIZJ = c19244910Aq2.LIZJ();
                if (arrayListLIZJ == null || (c19244810Ap = arrayListLIZJ.get(i - sectionList.size())) == null) {
                    return;
                }
                C19244510Am c19244510AmLJIIIIZZ = c19244910Aq2.LJIIIIZZ();
                if (c19244510AmLJIIIIZZ != null && (interfaceC19245210AtLIZ = c19244510AmLJIIIIZZ.LIZ()) != null && interfaceC19245210AtLIZ.getTitle() != null) {
                    title = c19244910Aq2.LJIIIIZZ().LIZ().getTitle();
                } else {
                    title = this.w;
                }
                AbstractC19245310Au abstractC19245310Au = (AbstractC19245310Au) viewHolder;
                C19245410Av c19245410AvLIZLLL = c19244910Aq2.LIZLLL();
                C10CE c10ce = C10CE.LIZ;
                int iLJIIJ = c19244910Aq2.LJIIJ();
                c10ce.getClass();
                SectionInteractType sectionInteractTypeLJII = C10CE.LJII(iLJIIJ);
                PadChannelSectionType padChannelSectionTypeLJIIIIZZ2 = C10CE.LJIIIIZZ(c19244910Aq2.LJIIJJI());
                C10CJ c10cj2 = this.v;
                if (title == null) {
                    title = "";
                }
                abstractC19245310Au.l2(new C192426109t(c19244810Ap, c19245410AvLIZLLL, sectionInteractTypeLJII, padChannelSectionTypeLJIIIIZZ2, c10cj2, title, this.F));
                return;
            }
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("wrong section type for Feed Section: ");
            sb2.append(c19244910Aq2.LJIIJJI());
            C109X.LIZIZ("BaseGridPageWrapperOptAdapter", StringBuilderCache.release(sb2));
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C10B4(C10CJ pageKey, String str, RecyclerView recyclerView, ChannelDataViewModel mainViewModel, Context ctx) {
        super(pageKey, str, recyclerView, mainViewModel, ctx);
        Intrinsics.checkNotNullParameter(pageKey, "pageKey");
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        Intrinsics.checkNotNullParameter(mainViewModel, "mainViewModel");
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        this.Q = new ArrayList<>();
        C589470MxS c589470MxS = new C589470MxS();
        this.R = c589470MxS;
        this.x.setViewCacheExtension(c589470MxS);
    }
}
