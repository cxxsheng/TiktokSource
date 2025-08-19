package X;

import Y.ACListenerS39S0200000_26;
import Y.AConsumerS113S0100000_26;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Outline;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewOutlineProvider;
import android.widget.HorizontalScrollView;
import android.widget.LinearLayout;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelProviders;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.discover.commodity.api.v3.VideoQueryData;
import com.ss.android.ugc.aweme.search.api.business.ISearchBusinessService;
import com.ss.android.ugc.aweme.search.model.SearchEnterParam;
import com.ss.android.ugc.aweme.search.model.commodity.CommodityResultParam;
import com.ss.android.ugc.aweme.search.vision.model.data.PhotoEnterModel;
import com.ss.android.ugc.aweme.search.vision.result.abtest.PhotoSearchUIRefactorAB;
import com.ss.android.ugc.aweme.search.vision.result.content.card.PicSearchEntityClick;
import com.ss.android.ugc.aweme.search.vision.result.content.card.PicSearchEntityShow;
import com.ss.android.ugc.aweme.search.vision.result.content.card.PicSearchModuleEvent;
import com.ss.android.ugc.aweme.search.vision.videosearch.view.VideoCornerBorderBackgroundView;
import defpackage.v2;
import io.reactivex.Observable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS910S0100000_26;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* renamed from: X.0h9t, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1197500h9t extends HorizontalScrollView {
    public LinearLayout a;
    public C1198100hAr b;
    public C1197920hAZ c;
    public C1197420h9l d;
    public C1189180gwT e;
    public InterfaceC1198180hAz f;
    public final List<C1197580hA1> g;
    public Function2<? super Integer, ? super Boolean, Unit> h;
    public String i;
    public String j;

    public final int getItemCount() {
        LinearLayout linearLayout = this.a;
        if (linearLayout != null) {
            return linearLayout.getChildCount();
        }
        return 0;
    }

    public final C1197580hA1 getSelectedEntityModel() {
        List<C1197580hA1> list = this.g;
        ArrayList arrayList = new ArrayList();
        for (C1197580hA1 c1197580hA1 : list) {
            if (c1197580hA1.LJFF) {
                arrayList.add(c1197580hA1);
            }
        }
        return (C1197580hA1) CollectionsKt___CollectionsKt.getOrNull(arrayList, 0);
    }

    public final void setCropImageCountChange(Function2<? super Integer, ? super Boolean, Unit> cropImageCountChange) {
        Intrinsics.checkNotNullParameter(cropImageCountChange, "cropImageCountChange");
        this.h = cropImageCountChange;
    }

    @Override // android.widget.HorizontalScrollView, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.vis.vid33.v.VideoThumbCard", "com_ss_android_ugc_aweme_search_vision_videosearch_view_VideoThumbCard_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1197500h9t(Context context) {
        super(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        C1164630gIs c1164630gIsLJJJJZI = null;
        this.g = new ArrayList();
        LayoutInflater.from(context).inflate(R.layout.__res_0x7f0d31a7, this);
        this.a = (LinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.container);
        if (getContext() instanceof FragmentActivity) {
            Context context2 = getContext();
            Intrinsics.checkNotNull(context2, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
            FragmentActivity activity = (FragmentActivity) context2;
            Intrinsics.checkNotNullParameter(activity, "activity");
            this.b = (C1198100hAr) ViewModelProviders.of(activity).get(C1198100hAr.class);
            Context context3 = getContext();
            Intrinsics.checkNotNull(context3, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
            this.c = C1197910hAY.LIZ((FragmentActivity) context3);
            ISearchBusinessService.LIZ.getClass();
            ISearchBusinessService iSearchBusinessServiceLIZIZ = C877210YMq.LIZIZ();
            if (iSearchBusinessServiceLIZIZ != null) {
                Context context4 = getContext();
                c1164630gIsLJJJJZI = iSearchBusinessServiceLIZIZ.LJJJJZI(context4 instanceof FragmentActivity ? (FragmentActivity) context4 : null);
            }
            this.f = c1164630gIsLJJJJZI;
        }
        C1198100hAr c1198100hAr = this.b;
        if (c1198100hAr != null) {
            c1198100hAr.a = this;
        }
        if (PhotoSearchUIRefactorAB.LIZ()) {
            LinearLayout linearLayout = this.a;
            if (linearLayout != null) {
                float f = 2;
                linearLayout.setPadding(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), 0, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), 0);
            }
            setOutlineProvider(new C10838045p(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 16, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))));
            setClipToOutline(true);
            return;
        }
        LinearLayout linearLayout2 = this.a;
        if (linearLayout2 == null) {
            return;
        }
        linearLayout2.setPadding(0, 0, 0, 0);
    }

    public final void setData(List<String> list) {
        String searchEnterFrom;
        String enterFrom;
        String enterMethod;
        PhotoEnterModel photoEnterModel;
        String enterFromSecond;
        SearchEnterParam searchEnterParamNa0;
        PhotoEnterModel photoEnterModel2;
        PhotoEnterModel photoEnterModel3;
        int childCount = 0;
        if (list != null && !list.isEmpty()) {
            LinearLayout linearLayout = this.a;
            if (linearLayout != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(linearLayout);
            }
            if (((ArrayList) this.g).size() == 0) {
                PicSearchModuleEvent picSearchModuleEvent = new PicSearchModuleEvent();
                C8398039t c8398039t = InterfaceC1992507kW.LIZ;
                picSearchModuleEvent.LJ("words_source", "photo_search", c8398039t);
                C1189180gwT c1189180gwT = this.e;
                String str = null;
                if (c1189180gwT != null && (photoEnterModel3 = c1189180gwT.a) != null) {
                    searchEnterFrom = photoEnterModel3.getSearchEnterFrom();
                } else {
                    searchEnterFrom = null;
                }
                picSearchModuleEvent.LJ("search_position", searchEnterFrom, c8398039t);
                C1189180gwT c1189180gwT2 = this.e;
                if (c1189180gwT2 != null && (photoEnterModel2 = c1189180gwT2.a) != null) {
                    enterFrom = photoEnterModel2.getEnterFrom();
                } else {
                    enterFrom = null;
                }
                if (Intrinsics.areEqual(enterFrom, "search_order_center")) {
                    InterfaceC1198180hAz interfaceC1198180hAz = this.f;
                    if (interfaceC1198180hAz != null && (searchEnterParamNa0 = interfaceC1198180hAz.na0()) != null) {
                        enterFromSecond = searchEnterParamNa0.getEnterFromSecond();
                    } else {
                        enterFromSecond = null;
                    }
                    picSearchModuleEvent.LIZLLL("enter_from_second", enterFromSecond);
                }
                C1189180gwT c1189180gwT3 = this.e;
                if (c1189180gwT3 != null && (photoEnterModel = c1189180gwT3.a) != null) {
                    enterMethod = photoEnterModel.getEnterMethod();
                } else {
                    enterMethod = null;
                }
                picSearchModuleEvent.LJ("photo_source", enterMethod, c8398039t);
                C1197420h9l c1197420h9l = this.d;
                if (c1197420h9l != null) {
                    str = c1197420h9l.j;
                }
                picSearchModuleEvent.LJ("raw_pic", str, c8398039t);
                picSearchModuleEvent.LJ("words_num", String.valueOf(list.size()), c8398039t);
                picSearchModuleEvent.post();
            }
            ((ArrayList) this.g).clear();
            int i = 0;
            for (Object obj : list) {
                int i2 = i + 1;
                if (i < 0) {
                    CollectionsKt__CollectionsKt.throwIndexOverflow();
                }
                LIZ(this, i, (String) obj, false, null, 112);
                i = i2;
            }
            setCropImageSelected(0);
            Function2<? super Integer, ? super Boolean, Unit> function2 = this.h;
            if (function2 != null) {
                LinearLayout linearLayout2 = this.a;
                if (linearLayout2 != null) {
                    childCount = linearLayout2.getChildCount();
                }
                function2.invoke(Integer.valueOf(childCount), Boolean.FALSE);
            }
        }
    }

    private final void setCropImageSelected(int i) throws Resources.NotFoundException {
        boolean z;
        ViewGroup.LayoutParams layoutParams;
        ViewGroup.LayoutParams layoutParams2;
        Iterator it = ((ArrayList) this.g).iterator();
        int i2 = 0;
        while (it.hasNext()) {
            Object next = it.next();
            int i3 = i2 + 1;
            if (i2 < 0) {
                CollectionsKt__CollectionsKt.throwIndexOverflow();
            }
            C1197580hA1 c1197580hA1 = (C1197580hA1) next;
            if (i2 == i) {
                z = true;
            } else {
                z = false;
            }
            c1197580hA1.LJFF = z;
            if (PhotoSearchUIRefactorAB.LIZ()) {
                Drawable drawable = null;
                if (z) {
                    ViewGroup.LayoutParams layoutParams3 = c1197580hA1.LJIIJJI.getLayoutParams();
                    layoutParams3.width = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 20, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                    float f = 42;
                    layoutParams3.height = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                    c1197580hA1.LJIIJJI.setAlpha(1.0f);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(c1197580hA1.LJIIJJI, layoutParams3);
                    View view = c1197580hA1.LJIILIIL;
                    if (view != null) {
                        layoutParams2 = view.getLayoutParams();
                        if (layoutParams2 != null) {
                            layoutParams2.width = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                            layoutParams2.height = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                        }
                    } else {
                        layoutParams2 = null;
                    }
                    View view2 = c1197580hA1.LJIILIIL;
                    if (view2 != null) {
                        Resources resources = view2.getResources();
                        if (resources != null) {
                            drawable = resources.getDrawable(R.drawable.__res_0x7f084b89);
                        }
                        view2.setBackground(drawable);
                    }
                    View view3 = c1197580hA1.LJIILIIL;
                    if (view3 != null) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view3, layoutParams2);
                    }
                    View view4 = c1197580hA1.LJIILJJIL;
                    if (view4 != null) {
                        view4.setVisibility(0);
                    }
                    C1197420h9l c1197420h9l = c1197580hA1.LIZJ;
                    if (c1197420h9l != null) {
                        c1197420h9l.f3051t.setValue(Integer.valueOf(c1197580hA1.LJI));
                    }
                } else {
                    ViewGroup.LayoutParams layoutParams4 = c1197580hA1.LJIIJJI.getLayoutParams();
                    layoutParams4.width = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 14, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                    float f2 = 40;
                    layoutParams4.height = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                    c1197580hA1.LJIIJJI.setAlpha(0.8f);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(c1197580hA1.LJIIJJI, layoutParams4);
                    View view5 = c1197580hA1.LJIILIIL;
                    if (view5 != null) {
                        layoutParams = view5.getLayoutParams();
                        if (layoutParams != null) {
                            layoutParams.width = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                            layoutParams.height = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                        }
                    } else {
                        layoutParams = null;
                    }
                    View view6 = c1197580hA1.LJIILIIL;
                    if (view6 != null) {
                        Resources resources2 = view6.getResources();
                        if (resources2 != null) {
                            drawable = resources2.getDrawable(R.drawable.__res_0x7f084b8a);
                        }
                        view6.setBackground(drawable);
                    }
                    View view7 = c1197580hA1.LJIILIIL;
                    if (view7 != null) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view7, layoutParams);
                    }
                    View view8 = c1197580hA1.LJIILJJIL;
                    if (view8 != null) {
                        view8.setVisibility(4);
                    }
                }
            } else {
                VideoCornerBorderBackgroundView videoCornerBorderBackgroundView = c1197580hA1.LJIIL;
                if (videoCornerBorderBackgroundView != null) {
                    videoCornerBorderBackgroundView.setSeleted(z);
                }
                VideoCornerBorderBackgroundView videoCornerBorderBackgroundView2 = c1197580hA1.LJIIL;
                if (videoCornerBorderBackgroundView2 != null) {
                    videoCornerBorderBackgroundView2.invalidate();
                }
            }
            i2 = i3;
        }
    }

    public final void LIZJ(String str, String str2, List<VideoQueryData> list) {
        String searchEnterFrom;
        PhotoEnterModel photoEnterModel;
        this.i = str;
        this.j = str2;
        int childCount = 0;
        if (list != null && !list.isEmpty()) {
            LinearLayout linearLayout = this.a;
            if (linearLayout != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(linearLayout);
            }
            if (((ArrayList) this.g).size() == 0) {
                String strValueOf = String.valueOf(list.size());
                PicSearchModuleEvent picSearchModuleEvent = new PicSearchModuleEvent();
                C8398039t c8398039t = InterfaceC1992507kW.LIZ;
                picSearchModuleEvent.LJ("words_num", strValueOf, c8398039t);
                picSearchModuleEvent.LJ("words_source", "photo_search", c8398039t);
                picSearchModuleEvent.LJ("group_id", this.i, c8398039t);
                C1189180gwT c1189180gwT = this.e;
                if (c1189180gwT != null && (photoEnterModel = c1189180gwT.a) != null) {
                    searchEnterFrom = photoEnterModel.getSearchEnterFrom();
                } else {
                    searchEnterFrom = null;
                }
                picSearchModuleEvent.LJ("search_position", searchEnterFrom, c8398039t);
                picSearchModuleEvent.LJ("photo_source", "comment_find_similar", c8398039t);
                picSearchModuleEvent.post();
            }
            ((ArrayList) this.g).clear();
            int i = 0;
            for (Object obj : list) {
                int i2 = i + 1;
                if (i < 0) {
                    CollectionsKt__CollectionsKt.throwIndexOverflow();
                }
                VideoQueryData videoQueryData = (VideoQueryData) obj;
                String detection = videoQueryData.getDetection();
                if (detection == null) {
                    detection = "";
                }
                LIZ(this, i, detection, true, videoQueryData, 64);
                i = i2;
            }
            setCropImageSelected(0);
            Function2<? super Integer, ? super Boolean, Unit> function2 = this.h;
            if (function2 != null) {
                LinearLayout linearLayout2 = this.a;
                if (linearLayout2 != null) {
                    childCount = linearLayout2.getChildCount();
                }
                function2.invoke(Integer.valueOf(childCount), Boolean.FALSE);
            }
        }
    }

    public static void LIZ(final C1197500h9t c1197500h9t, int i, String detection, boolean z, VideoQueryData videoQueryData, int i2) throws Throwable {
        int i3;
        String searchEnterFrom;
        String enterFrom;
        String enterMethod;
        String str;
        String str2;
        PhotoEnterModel photoEnterModel;
        String searchImageUrl;
        PhotoEnterModel photoEnterModel2;
        PhotoEnterModel photoEnterModel3;
        PhotoEnterModel photoEnterModel4;
        String enterFromSecond;
        SearchEnterParam searchEnterParamNa0;
        PhotoEnterModel photoEnterModel5;
        PhotoEnterModel photoEnterModel6;
        ViewGroup.MarginLayoutParams marginLayoutParams;
        String detection2;
        String queryId;
        String imageUri;
        String searchEnterFrom2;
        PhotoEnterModel photoEnterModel7;
        String tosId;
        if ((i2 & 16) != 0) {
            z = false;
        }
        String localFilePath = null;
        if ((i2 & 32) != 0) {
            videoQueryData = null;
        }
        c1197500h9t.getClass();
        C1197920hAZ c1197920hAZ = c1197500h9t.c;
        C1197420h9l c1197420h9l = c1197500h9t.d;
        C1189180gwT c1189180gwT = c1197500h9t.e;
        InterfaceC1198180hAz interfaceC1198180hAz = c1197500h9t.f;
        if (PhotoSearchUIRefactorAB.LIZ()) {
            i3 = R.layout.__res_0x7f0d3216;
        } else {
            i3 = R.layout.__res_0x7f0d3215;
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(c1197500h9t.getContext()), i3, c1197500h9t, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        C1197580hA1 c1197580hA1 = new C1197580hA1(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, c1197920hAZ, c1197420h9l, c1189180gwT, interfaceC1198180hAz);
        c1197580hA1.LJI = i;
        c1197580hA1.LJIILL = false;
        String strLIZ = "";
        if (z) {
            String str3 = c1197500h9t.i;
            if (videoQueryData == null || (detection2 = videoQueryData.getDetection()) == null) {
                detection2 = "";
            }
            c1197580hA1.LJII = detection2;
            if (videoQueryData == null || (queryId = videoQueryData.getQueryId()) == null) {
                queryId = "";
            }
            c1197580hA1.LJIIIZ = queryId;
            if (videoQueryData == null || (imageUri = videoQueryData.getImageUri()) == null) {
                imageUri = "";
            }
            c1197580hA1.LJIIIIZZ = imageUri;
            if (videoQueryData != null && (tosId = videoQueryData.getTosId()) != null) {
                strLIZ = tosId;
            }
            c1197580hA1.LJIIJ = strLIZ;
            PicSearchEntityShow picSearchEntityShow = new PicSearchEntityShow();
            C8398039t c8398039t = InterfaceC1992507kW.LIZ;
            picSearchEntityShow.LJ("words_source", "photo_search", c8398039t);
            picSearchEntityShow.LJ("words_position", String.valueOf(c1197580hA1.LJI), c8398039t);
            picSearchEntityShow.LJ("key_id", c1197580hA1.LJIIIZ, c8398039t);
            picSearchEntityShow.LJ("group_id", str3, c8398039t);
            C1189180gwT c1189180gwT2 = c1197580hA1.LIZLLL;
            if (c1189180gwT2 != null && (photoEnterModel7 = c1189180gwT2.a) != null) {
                searchEnterFrom2 = photoEnterModel7.getSearchEnterFrom();
            } else {
                searchEnterFrom2 = null;
            }
            picSearchEntityShow.LJ("search_position", searchEnterFrom2, c8398039t);
            picSearchEntityShow.LJ("photo_source", "comment_find_similar", c8398039t);
            picSearchEntityShow.post();
            C1197920hAZ c1197920hAZ2 = c1197580hA1.LIZIZ;
            if (c1197920hAZ2 != null) {
                String str4 = c1197580hA1.LJIIIIZZ;
                Context context = c1197580hA1.LIZ.getContext();
                int iDip2Px = (int) UIUtils.dip2Px(c1197580hA1.LIZ.getContext(), 40.0f);
                c1197920hAZ2.getClass();
                Observable observableYk1 = C1197920hAZ.Yk1(10.0f, iDip2Px, context, str4, null);
                if (observableYk1 != null) {
                    observableYk1.subscribe(new AConsumerS113S0100000_26(new ALambdaS910S0100000_26(c1197580hA1, 624), 50), new AConsumerS113S0100000_26(new ALambdaS910S0100000_26(c1197580hA1, 625), 50));
                }
            }
        } else if (!TextUtils.isEmpty(null)) {
            C1197920hAZ c1197920hAZ3 = c1197580hA1.LIZIZ;
            if (c1197920hAZ3 != null) {
                Context context2 = c1197580hA1.LIZ.getContext();
                int iDip2Px2 = (int) UIUtils.dip2Px(c1197580hA1.LIZ.getContext(), 40.0f);
                c1197920hAZ3.getClass();
                Observable observableYk12 = C1197920hAZ.Yk1(10.0f, iDip2Px2, context2, null, null);
                if (observableYk12 != null) {
                    observableYk12.subscribe(new AConsumerS113S0100000_26(new ALambdaS910S0100000_26(c1197580hA1, 628), 50), new AConsumerS113S0100000_26(new ALambdaS910S0100000_26(c1197580hA1, 629), 50));
                }
            }
        } else {
            Intrinsics.checkNotNullParameter(detection, "detection");
            c1197580hA1.LJII = detection;
            int i4 = c1197580hA1.LJI;
            boolean z2 = c1197580hA1.LJIILL;
            PicSearchEntityShow picSearchEntityShow2 = new PicSearchEntityShow();
            C8398039t c8398039t2 = InterfaceC1992507kW.LIZ;
            picSearchEntityShow2.LJ("words_source", "photo_search", c8398039t2);
            C1189180gwT c1189180gwT3 = c1197580hA1.LIZLLL;
            if (c1189180gwT3 != null && (photoEnterModel6 = c1189180gwT3.a) != null) {
                searchEnterFrom = photoEnterModel6.getSearchEnterFrom();
            } else {
                searchEnterFrom = null;
            }
            picSearchEntityShow2.LJ("search_position", searchEnterFrom, c8398039t2);
            C1189180gwT c1189180gwT4 = c1197580hA1.LIZLLL;
            if (c1189180gwT4 != null && (photoEnterModel5 = c1189180gwT4.a) != null) {
                enterFrom = photoEnterModel5.getEnterFrom();
            } else {
                enterFrom = null;
            }
            if (Intrinsics.areEqual(enterFrom, "search_order_center")) {
                InterfaceC1198180hAz interfaceC1198180hAz2 = c1197580hA1.LJ;
                if (interfaceC1198180hAz2 != null && (searchEnterParamNa0 = interfaceC1198180hAz2.na0()) != null) {
                    enterFromSecond = searchEnterParamNa0.getEnterFromSecond();
                } else {
                    enterFromSecond = null;
                }
                picSearchEntityShow2.LIZLLL("enter_from_second", enterFromSecond);
            }
            C1189180gwT c1189180gwT5 = c1197580hA1.LIZLLL;
            if (c1189180gwT5 != null && (photoEnterModel4 = c1189180gwT5.a) != null) {
                enterMethod = photoEnterModel4.getEnterMethod();
            } else {
                enterMethod = null;
            }
            picSearchEntityShow2.LJ("photo_source", enterMethod, c8398039t2);
            C1197420h9l c1197420h9l2 = c1197580hA1.LIZJ;
            if (c1197420h9l2 != null) {
                str = c1197420h9l2.j;
            } else {
                str = null;
            }
            picSearchEntityShow2.LJ("raw_pic", str, c8398039t2);
            picSearchEntityShow2.LJ("entity_coord", detection, c8398039t2);
            if (z2) {
                str2 = ProfileManager.VERSION;
            } else {
                str2 = "0";
            }
            picSearchEntityShow2.LJ("is_user_add", str2, c8398039t2);
            picSearchEntityShow2.LJ("words_position", String.valueOf(i4), c8398039t2);
            picSearchEntityShow2.post();
            C1189180gwT c1189180gwT6 = c1197580hA1.LIZLLL;
            if (c1189180gwT6 != null && (photoEnterModel2 = c1189180gwT6.a) != null && photoEnterModel2.getLocalFilePath() != null) {
                C1189180gwT c1189180gwT7 = c1197580hA1.LIZLLL;
                if (c1189180gwT7 != null && (photoEnterModel3 = c1189180gwT7.a) != null) {
                    localFilePath = photoEnterModel3.getLocalFilePath();
                }
                strLIZ = C526720KeR.LIZ(localFilePath);
            } else {
                C1189180gwT c1189180gwT8 = c1197580hA1.LIZLLL;
                if (c1189180gwT8 != null && (photoEnterModel = c1189180gwT8.a) != null && (searchImageUrl = photoEnterModel.getSearchImageUrl()) != null) {
                    strLIZ = searchImageUrl;
                }
            }
            if (c1197580hA1.LIZIZ != null) {
                Observable observableYk13 = C1197920hAZ.Yk1(10.0f, (int) UIUtils.dip2Px(c1197580hA1.LIZ.getContext(), 40.0f), c1197580hA1.LIZ.getContext(), strLIZ, detection);
                if (observableYk13 != null) {
                    observableYk13.subscribe(new AConsumerS113S0100000_26(new ALambdaS910S0100000_26(c1197580hA1, 626), 50), new AConsumerS113S0100000_26(new ALambdaS910S0100000_26(c1197580hA1, 627), 50));
                }
            }
        }
        LinearLayout linearLayout = c1197500h9t.a;
        if (linearLayout != null) {
            linearLayout.addView(c1197580hA1.LIZ);
        }
        if (!PhotoSearchUIRefactorAB.LIZ()) {
            ViewGroup.LayoutParams layoutParams = c1197580hA1.LIZ.getLayoutParams();
            if ((layoutParams instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams) != null) {
                float f = 4;
                marginLayoutParams.setMarginStart(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
                marginLayoutParams.setMarginEnd(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(c1197580hA1.LIZ, marginLayoutParams);
            }
        }
        c1197580hA1.LIZ.setOutlineProvider(new ViewOutlineProvider() { // from class: X.0hAJ
            @Override // android.view.ViewOutlineProvider
            public final void getOutline(View view, Outline outline) {
                float f2;
                Intrinsics.checkNotNullParameter(view, "view");
                Intrinsics.checkNotNullParameter(outline, "outline");
                if (PhotoSearchUIRefactorAB.LIZ()) {
                    f2 = 12.0f;
                } else {
                    f2 = 8.0f;
                }
                outline.setRoundRect(0, 0, view.getWidth(), view.getHeight(), UIUtils.dip2Px(this.LIZ.getContext(), f2));
            }
        });
        c1197580hA1.LIZ.setClipToOutline(true);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(c1197580hA1.LIZ, new ACListenerS39S0200000_26(c1197580hA1, c1197500h9t, 27));
        ((ArrayList) c1197500h9t.g).add(c1197580hA1);
    }

    public final void LIZIZ(Integer num, String str, String str2, String str3, String str4, String str5, String str6, String str7, CommodityResultParam commodityResultParam) {
        String searchEnterFrom;
        String enterFrom;
        PhotoEnterModel photoEnterModel;
        PhotoEnterModel photoEnterModel2;
        PhotoEnterModel photoEnterModel3;
        if (num != null) {
            num.intValue();
            C1197580hA1 c1197580hA1 = (C1197580hA1) CollectionsKt___CollectionsKt.getOrNull(this.g, num.intValue());
            if (c1197580hA1 == null || c1197580hA1.LJFF) {
                return;
            }
            int iIntValue = num.intValue();
            String str8 = c1197580hA1.LJIIIZ;
            PicSearchEntityClick picSearchEntityClick = new PicSearchEntityClick();
            C8398039t c8398039t = InterfaceC1992507kW.LIZ;
            picSearchEntityClick.LJ("words_source", "photo_search", c8398039t);
            picSearchEntityClick.LJ("words_position", String.valueOf(iIntValue), c8398039t);
            picSearchEntityClick.LJ("key_id", str8, c8398039t);
            picSearchEntityClick.LJ("group_id", this.i, c8398039t);
            C1189180gwT c1189180gwT = this.e;
            String federationInfo = null;
            if (c1189180gwT != null && (photoEnterModel3 = c1189180gwT.a) != null) {
                searchEnterFrom = photoEnterModel3.getSearchEnterFrom();
            } else {
                searchEnterFrom = null;
            }
            picSearchEntityClick.LJ("search_position", searchEnterFrom, c8398039t);
            picSearchEntityClick.LJ("photo_source", "comment_find_similar", c8398039t);
            picSearchEntityClick.post();
            C1197420h9l c1197420h9l = this.d;
            if (c1197420h9l != null) {
                C1197730hAG c1197730hAG = new C1197730hAG();
                c1197730hAG.LIZ = str;
                c1197730hAG.LIZIZ = str2;
                c1197730hAG.LIZLLL = str3;
                c1197730hAG.LIZJ = str4;
                c1197730hAG.LJ = str5;
                c1197730hAG.LJFF = str6;
                C1189180gwT c1189180gwT2 = this.e;
                if (c1189180gwT2 != null && (photoEnterModel2 = c1189180gwT2.a) != null) {
                    enterFrom = photoEnterModel2.getEnterFrom();
                } else {
                    enterFrom = null;
                }
                c1197730hAG.LJI = enterFrom;
                c1197730hAG.LJII = str7;
                C1189180gwT c1189180gwT3 = this.e;
                if (c1189180gwT3 != null && (photoEnterModel = c1189180gwT3.a) != null) {
                    federationInfo = photoEnterModel.getFederationInfo();
                }
                c1197730hAG.LJIIJJI = federationInfo;
                c1197420h9l.fl1(c1197730hAG, commodityResultParam);
            }
            setCropImageSelected(c1197580hA1.LJI);
        }
    }
}
