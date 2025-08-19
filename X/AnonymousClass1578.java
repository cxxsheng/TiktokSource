package X;

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.text.style.ForegroundColorSpan;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.tools.DuxUnitExtensionKt;
import com.bytedance.keva.Keva;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.reflect.TypeToken;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.im.IMInternalProxy;
import com.ss.android.ugc.aweme.im.service.service.IImMiscService;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.notification.ab.GeneralNoticeSidebarCompressExperiment;
import com.ss.android.ugc.aweme.notification.ab.GeneralNoticeSidebarHighlightExperiment;
import com.ss.android.ugc.aweme.notification.ab.SideBarNoticeContentSizeSettings;
import com.ss.android.ugc.aweme.socialnotice.bean.BaseNotice;
import com.ss.android.ugc.aweme.socialnotice.bean.MultiNoticeResponse;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallScope;
import defpackage.v2;
import io.reactivex.Single;
import io.reactivex.SingleObserver;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

/* renamed from: X.1578, reason: invalid class name */
/* loaded from: classes37.dex */
public final class AnonymousClass1578 extends LinearLayout implements C0XGB {
    public Function2<? super Boolean, ? super Boolean, Unit> a;
    public boolean b;
    public List<AnonymousClass1577> c;

    @Override // X.C0XGB
    public final void LJ() throws Throwable {
        LJFF(false);
    }

    @Override // X.C0XGB
    public final void LIZ() {
        if (!EventBusWrapper.isRegistered(this)) {
            EventBusWrapper.register(this);
        }
    }

    @Override // X.C0XGB
    public final void LIZJ() {
        if (EventBusWrapper.isRegistered(this)) {
            EventBusWrapper.unregister(this);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        if (EventBusWrapper.isRegistered(this)) {
            EventBusWrapper.unregister(this);
        }
    }

    @Override // X.C0XGB
    public int[] getShowFormArray() {
        int[] iArr;
        List<AnonymousClass1577> list = this.c;
        if (list != null) {
            iArr = new int[list.size()];
        } else {
            iArr = null;
        }
        List<AnonymousClass1577> list2 = this.c;
        if (list2 != null) {
            int i = 0;
            for (Object obj : list2) {
                int i2 = i + 1;
                if (i < 0) {
                    CollectionsKt__CollectionsKt.throwIndexOverflow();
                }
                Integer num = ((AnonymousClass1577) obj).LJII;
                if (num != null) {
                    int iIntValue = num.intValue();
                    if (iArr != null) {
                        iArr[i] = iIntValue;
                    }
                }
                i = i2;
            }
        }
        return iArr;
    }

    @Override // X.C0XGB
    public final void LIZIZ() {
        int iIntValue = ((Number) SideBarNoticeContentSizeSettings.LIZ.getValue()).intValue();
        if (iIntValue <= 0) {
            IMLog.i("sidebar content size less than 0, no content view created");
            return;
        }
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2);
        layoutParams.topMargin = DuxUnitExtensionKt.dp2px(16);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this, layoutParams);
        boolean z = true;
        int i = 0;
        if (((C20301214Ox) GeneralNoticeSidebarCompressExperiment.LIZIZ.getValue()).LIZIZ() != 1) {
            z = false;
        }
        do {
            View viewInflate = LayoutInflater.from(getContext()).inflate(R.layout.__res_0x7f0d0509, (ViewGroup) null);
            ViewGroup.MarginLayoutParams marginLayoutParams = new ViewGroup.MarginLayoutParams(-1, -2);
            if (i != 0) {
                marginLayoutParams.topMargin = DuxUnitExtensionKt.dp2px(16);
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewInflate, marginLayoutParams);
            viewInflate.setVisibility(8);
            addView(viewInflate);
            InterfaceC1865840yXr awemeMain = PlatformAbility.LIZIZ.getAwemeMain();
            TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.zot);
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.icon);
            Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
            awemeMain.d1(textView, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.time), z);
            i++;
        } while (i < iIntValue);
    }

    @Override // X.C0XGB
    public final void LIZLLL(Function2<? super Boolean, ? super Boolean, Unit> function2) {
        this.a = function2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AnonymousClass1578(Context context) {
        super(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        setOrientation(1);
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onNoticeCountClearEvent(C205081156m event) throws Throwable {
        Intrinsics.checkNotNullParameter(event, "event");
        IMLog.i("sidebar notification receive clear=1 event");
        LJFF(this.b);
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onSideBarNoticeUpdateEvent(AnonymousClass1579 event) throws Throwable {
        Intrinsics.checkNotNullParameter(event, "event");
        IMLog.i("sidebar notification receive back from notice list event");
        LJFF(true);
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onSideBarNoticeUpdateEvent(C205083156o event) throws Throwable {
        Intrinsics.checkNotNullParameter(event, "event");
        IMLog.i("sidebar notification receive long push event");
        LJFF(this.b);
    }

    /* JADX WARN: Type inference failed for: r0v5, types: [T, kotlin.Unit] */
    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onSideBarNoticeUpdateEvent(AnonymousClass1586 event) {
        Function2<? super Boolean, ? super Boolean, Unit> function2;
        Intrinsics.checkNotNullParameter(event, "event");
        IMLog.i("sidebar notification receive count_v2 event");
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            callScope.getCallResult().value = Unit.INSTANCE;
        }
        callScope.getCallResult();
        if (this.b && (function2 = this.a) != null) {
            Boolean bool = Boolean.FALSE;
            function2.invoke(bool, bool);
        }
    }

    @Override // android.view.View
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.no.si.v.sid12", "com_ss_android_ugc_aweme_notification_sidebar_view_SideBarNoticeContentView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: Type inference failed for: r2v3, types: [X.1574] */
    public final void LJFF(final boolean z) throws Throwable {
        if (!Intrinsics.areEqual(C205094156z.LIZ(), "")) {
            try {
                Object objFromJson = GsonUtil.fromJson(C205094156z.LIZ(), new TypeToken<List<? extends AnonymousClass1577>>() { // from class: X.0zzu
                }.getType());
                Intrinsics.checkNotNullExpressionValue(objFromJson, "fromJson(...)");
                List<AnonymousClass1577> list = (List) objFromJson;
                IMLog.i("sidebar notification cache is empty " + list.isEmpty());
                LJI(list, false);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.no.si.v.sid12", "lowca", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        List<C205079156k> list2 = C205093156y.LIZ;
        final ?? r2 = new AnonymousClass1573() { // from class: X.1574
            @Override // X.AnonymousClass1573
            public final void onFail() {
                if (z) {
                    this.LIZ.LJI(new ArrayList(), true);
                }
            }

            @Override // X.AnonymousClass1573
            public final void onResult(List<AnonymousClass1577> result) {
                Intrinsics.checkNotNullParameter(result, "result");
                this.LIZ.LJI(result, z);
            }
        };
        if (!PlatformAbility.LIZIZ.getNetwork().LJIIJJI(C1740710vI2.LIZJ())) {
            r2.onFail();
        } else {
            Single.fromObservable(C158S.LIZ(C205093156y.LIZ, false)).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new SingleObserver<MultiNoticeResponse>() { // from class: X.1572
                @Override // io.reactivex.SingleObserver
                public final void onSubscribe(Disposable d) {
                    Intrinsics.checkNotNullParameter(d, "d");
                }

                @Override // io.reactivex.SingleObserver
                public final void onError(Throwable e) {
                    Intrinsics.checkNotNullParameter(e, "e");
                    CrashlyticsWrapper.logException(e);
                    IMLog.i("sidebar multi fetch fail");
                    AnonymousClass1573 anonymousClass1573 = r2;
                    if (anonymousClass1573 != null) {
                        anonymousClass1573.onFail();
                    }
                }

                @Override // io.reactivex.SingleObserver
                public final void onSuccess(MultiNoticeResponse multiNoticeResponse) {
                    AnonymousClass1561 anonymousClass1561;
                    List<BaseNotice> listLJIIL;
                    UrlModel urlModelLJIILL;
                    String strLJIILJJIL;
                    String strLJIILLIIL;
                    String strLJIJI;
                    String strLJI;
                    Integer numValueOf;
                    Object next;
                    MultiNoticeResponse multiNoticeResponse2 = multiNoticeResponse;
                    Intrinsics.checkNotNullParameter(multiNoticeResponse2, "multiNoticeResponse");
                    List<AnonymousClass1561> listLJJLIIIJLJLI = multiNoticeResponse2.LJJLIIIJLJLI();
                    int i = 0;
                    if (listLJJLIIIJLJLI != null) {
                        Iterator<T> it = listLJJLIIIJLJLI.iterator();
                        while (true) {
                            if (it.hasNext()) {
                                next = it.next();
                                if (((AnonymousClass1561) next).LJ() == AnonymousClass0356.LIZIZ) {
                                    break;
                                }
                            } else {
                                next = null;
                                break;
                            }
                        }
                        anonymousClass1561 = (AnonymousClass1561) next;
                    } else {
                        anonymousClass1561 = null;
                    }
                    ArrayList arrayList = new ArrayList();
                    if (anonymousClass1561 != null && (listLJIIL = anonymousClass1561.LJIIL()) != null) {
                        for (Object obj : listLJIIL) {
                            int i2 = i + 1;
                            if (i < 0) {
                                CollectionsKt__CollectionsKt.throwIndexOverflow();
                            }
                            BaseNotice baseNotice = (BaseNotice) obj;
                            if (i < ((Number) SideBarNoticeContentSizeSettings.LIZ.getValue()).intValue()) {
                                Intrinsics.checkNotNullParameter(baseNotice, "baseNotice");
                                C205137158q generalNoticeStruct = baseNotice.getGeneralNoticeStruct();
                                if (generalNoticeStruct != null) {
                                    urlModelLJIILL = generalNoticeStruct.LJIILL();
                                } else {
                                    urlModelLJIILL = null;
                                }
                                C205137158q generalNoticeStruct2 = baseNotice.getGeneralNoticeStruct();
                                if (generalNoticeStruct2 != null) {
                                    strLJIILJJIL = generalNoticeStruct2.LJIILJJIL();
                                } else {
                                    strLJIILJJIL = null;
                                }
                                C205137158q generalNoticeStruct3 = baseNotice.getGeneralNoticeStruct();
                                if (generalNoticeStruct3 != null) {
                                    strLJIILLIIL = generalNoticeStruct3.LJIILLIIL();
                                } else {
                                    strLJIILLIIL = null;
                                }
                                C205137158q generalNoticeStruct4 = baseNotice.getGeneralNoticeStruct();
                                if (generalNoticeStruct4 != null) {
                                    strLJIJI = generalNoticeStruct4.LJIJI();
                                } else {
                                    strLJIJI = null;
                                }
                                Long lValueOf = Long.valueOf(baseNotice.getCreateTime());
                                C205137158q generalNoticeStruct5 = baseNotice.getGeneralNoticeStruct();
                                if (generalNoticeStruct5 != null) {
                                    strLJI = generalNoticeStruct5.LJI();
                                } else {
                                    strLJI = null;
                                }
                                Boolean boolValueOf = Boolean.valueOf(baseNotice.hasRead);
                                C205137158q generalNoticeStruct6 = baseNotice.getGeneralNoticeStruct();
                                if (generalNoticeStruct6 != null) {
                                    numValueOf = Integer.valueOf(generalNoticeStruct6.LJIIZILJ());
                                } else {
                                    numValueOf = null;
                                }
                                arrayList.add(new AnonymousClass1577(urlModelLJIILL, strLJIILJJIL, strLJIILLIIL, strLJIJI, lValueOf, strLJI, boolValueOf, numValueOf));
                            }
                            i = i2;
                        }
                    }
                    if (true ^ arrayList.isEmpty()) {
                        Keva keva = C205094156z.LIZ;
                        String json = GsonUtil.toJson(arrayList);
                        Intrinsics.checkNotNullExpressionValue(json, "toJson(...)");
                        Keva keva2 = C205094156z.LIZ;
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append(C1857550yKU.LIZIZ());
                        sb.append("_key_notice_sidebar_multi_list");
                        keva2.storeString(StringBuilderCache.release(sb), json);
                    } else {
                        IMLog.i("sidebar multi fetch empty, clear cache");
                        Keva keva3 = C205094156z.LIZ;
                        Keva keva4 = C205094156z.LIZ;
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append(C1857550yKU.LIZIZ());
                        sb2.append("_key_notice_sidebar_multi_list");
                        keva4.storeString(StringBuilderCache.release(sb2), "");
                    }
                    AnonymousClass1573 anonymousClass1573 = r2;
                    if (anonymousClass1573 != null) {
                        anonymousClass1573.onResult(arrayList);
                    }
                }
            });
        }
    }

    public final void LJI(List<AnonymousClass1577> list, boolean z) {
        LightenImageRequestBuilder lightenImageRequestBuilderLoad;
        String strRelease;
        String newCreateTimeDescriptionForSessionList;
        this.c = list;
        Iterator<View> it = new C0WIX(this).iterator();
        int i = 0;
        while (true) {
            C0WIW c0wiw = (C0WIW) it;
            boolean z2 = true;
            if (!c0wiw.hasNext()) {
                break;
            }
            Object next = c0wiw.next();
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt__CollectionsKt.throwIndexOverflow();
            }
            View view = (View) next;
            view.setVisibility(8);
            if (list.size() > i) {
                AnonymousClass1577 anonymousClass1577 = list.get(i);
                view.setVisibility(0);
                SmartImageView smartImageView = (SmartImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.icon);
                smartImageView.setVisibility(0);
                String str = anonymousClass1577.LIZIZ;
                if (str != null && StringExtKt.isNotNullOrEmpty(str)) {
                    lightenImageRequestBuilderLoad = Lighten.load(anonymousClass1577.LIZIZ);
                } else {
                    lightenImageRequestBuilderLoad = Lighten.load(C2227308hI.LIZ(anonymousClass1577.LIZ));
                }
                lightenImageRequestBuilderLoad.callerId("SideBarNoticeHelper_icon");
                lightenImageRequestBuilderLoad.into(smartImageView);
                lightenImageRequestBuilderLoad.display();
                TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.zot);
                String str2 = "";
                if (!((Boolean) GeneralNoticeSidebarHighlightExperiment.LIZ.getValue()).booleanValue() || TextUtils.isEmpty(anonymousClass1577.LJFF)) {
                    strRelease = "";
                } else {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append('[');
                    sb.append(anonymousClass1577.LJFF);
                    sb.append(']');
                    strRelease = StringBuilderCache.release(sb);
                }
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append(anonymousClass1577.LIZJ);
                sb2.append((char) 65306);
                sb2.append(strRelease);
                sb2.append(anonymousClass1577.LIZLLL);
                String strRelease2 = StringBuilderCache.release(sb2);
                if (!TextUtils.isEmpty(anonymousClass1577.LJFF) && !Intrinsics.areEqual(anonymousClass1577.LJI, Boolean.TRUE)) {
                    int iLJLLLL = IMInternalProxy.get().getExperimentService().LJLLLL();
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(strRelease2);
                    int length = strRelease2.length();
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append(strRelease);
                    sb3.append(anonymousClass1577.LIZLLL);
                    int length2 = length - StringBuilderCache.release(sb3).length();
                    int length3 = strRelease2.length();
                    String str3 = anonymousClass1577.LIZLLL;
                    if (str3 != null) {
                        str2 = str3;
                    }
                    C1863050yTM c1863050yTM = new C1863050yTM(length2, length3 - str2.length(), iLJLLLL);
                    spannableStringBuilder.setSpan(new ForegroundColorSpan(c1863050yTM.LIZJ()), c1863050yTM.LIZIZ(), c1863050yTM.LIZ(), 33);
                    textView.setText(spannableStringBuilder);
                } else {
                    if (((C20301214Ox) GeneralNoticeSidebarCompressExperiment.LIZIZ.getValue()).LIZ() == 1) {
                        StringBuilder sb4 = StringBuilderCache.get();
                        sb4.append(anonymousClass1577.LIZJ);
                        sb4.append((char) 65306);
                        sb4.append(anonymousClass1577.LIZLLL);
                        strRelease2 = StringBuilderCache.release(sb4);
                    }
                    textView.setText(strRelease2);
                }
                TextView textView2 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.time);
                if (((C20301214Ox) GeneralNoticeSidebarCompressExperiment.LIZIZ.getValue()).LIZJ() != 1) {
                    z2 = false;
                }
                long jLongValue = 0;
                if (z2) {
                    IImMiscService miscService = IMInternalProxy.get().getMiscService();
                    Context context = view.getContext();
                    Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                    Long l = anonymousClass1577.LJ;
                    if (l != null) {
                        jLongValue = l.longValue();
                    }
                    newCreateTimeDescriptionForSessionList = miscService.getSlideBarNoticeTimeDescription(context, jLongValue * 1000);
                } else {
                    IImMiscService miscService2 = IMInternalProxy.get().getMiscService();
                    Context context2 = view.getContext();
                    Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
                    Long l2 = anonymousClass1577.LJ;
                    if (l2 != null) {
                        jLongValue = l2.longValue();
                    }
                    newCreateTimeDescriptionForSessionList = miscService2.getNewCreateTimeDescriptionForSessionList(context2, jLongValue * 1000);
                }
                textView2.setText(newCreateTimeDescriptionForSessionList);
            }
            i = i2;
        }
        if (!this.b && list.isEmpty()) {
            IMLog.i("sidebar notification show empty and data is empty, break");
            return;
        }
        Function2<? super Boolean, ? super Boolean, Unit> function2 = this.a;
        if (function2 != null) {
            function2.invoke(Boolean.valueOf(list.isEmpty()), Boolean.valueOf(z));
        }
        this.b = !list.isEmpty();
    }
}
