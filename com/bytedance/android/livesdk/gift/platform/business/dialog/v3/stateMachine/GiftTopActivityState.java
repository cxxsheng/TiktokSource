package com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine;

import X.C21116717da;
import X.C21117417dh;
import X.C21248617yr;
import X.InterfaceC21118517ds;
import com.bytedance.android.anya.MVIState;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.tools.kcp.modelx.runtime.FlexModel;
import com.xiaomi.mipush.sdk.MiPushMessage;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;

/* loaded from: classes27.dex */
public final class GiftTopActivityState extends MVIState<GiftTopActivityState> {
    public static final /* synthetic */ KProperty<Object>[] $$delegatedProperties;
    public static final Companion Companion;
    public static final IImageModel defaultImg;
    public final ReadOnlyProperty backgroundImg$delegate;
    public final ReadOnlyProperty buttonText$delegate;
    public final ReadOnlyProperty currentPageName$delegate;
    public final ReadOnlyProperty iconImage$delegate;
    public final ReadOnlyProperty progressBarData$delegate;
    public final ReadOnlyProperty schemeUrl$delegate;
    public final ReadOnlyProperty text$delegate;
    public final ReadOnlyProperty title$delegate;
    public final ReadOnlyProperty titleImg$delegate;

    /* loaded from: classes28.dex */
    public static final class Companion {
        public final IImageModel getDefaultImg() {
            return GiftTopActivityState.defaultImg;
        }
    }

    public final InterfaceC21118517ds<GiftTopActivityState, IImageModel> getBackgroundImg() {
        return (InterfaceC21118517ds) this.backgroundImg$delegate.getValue(this, $$delegatedProperties[5]);
    }

    public final InterfaceC21118517ds<GiftTopActivityState, String> getButtonText() {
        return (InterfaceC21118517ds) this.buttonText$delegate.getValue(this, $$delegatedProperties[3]);
    }

    public final InterfaceC21118517ds<GiftTopActivityState, String> getCurrentPageName() {
        return (InterfaceC21118517ds) this.currentPageName$delegate.getValue(this, $$delegatedProperties[6]);
    }

    public final InterfaceC21118517ds<GiftTopActivityState, IImageModel> getIconImage() {
        return (InterfaceC21118517ds) this.iconImage$delegate.getValue(this, $$delegatedProperties[7]);
    }

    public final InterfaceC21118517ds<GiftTopActivityState, PageProgressBarData> getProgressBarData() {
        return (InterfaceC21118517ds) this.progressBarData$delegate.getValue(this, $$delegatedProperties[8]);
    }

    public final InterfaceC21118517ds<GiftTopActivityState, String> getSchemeUrl() {
        return (InterfaceC21118517ds) this.schemeUrl$delegate.getValue(this, $$delegatedProperties[4]);
    }

    public final InterfaceC21118517ds<GiftTopActivityState, String> getText() {
        return (InterfaceC21118517ds) this.text$delegate.getValue(this, $$delegatedProperties[2]);
    }

    public final InterfaceC21118517ds<GiftTopActivityState, String> getTitle() {
        return (InterfaceC21118517ds) this.title$delegate.getValue(this, $$delegatedProperties[0]);
    }

    public final InterfaceC21118517ds<GiftTopActivityState, IImageModel> getTitleImg() {
        return (InterfaceC21118517ds) this.titleImg$delegate.getValue(this, $$delegatedProperties[1]);
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(GiftTopActivityState.class, MiPushMessage.KEY_TITLE, "getTitle()Lcom/bytedance/android/anya/SimpleProperty;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(GiftTopActivityState.class, "titleImg", "getTitleImg()Lcom/bytedance/android/anya/SimpleProperty;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(GiftTopActivityState.class, "text", "getText()Lcom/bytedance/android/anya/SimpleProperty;", 0);
        Reflection.property1(propertyReference1Impl3);
        PropertyReference1Impl propertyReference1Impl4 = new PropertyReference1Impl(GiftTopActivityState.class, "buttonText", "getButtonText()Lcom/bytedance/android/anya/SimpleProperty;", 0);
        Reflection.property1(propertyReference1Impl4);
        PropertyReference1Impl propertyReference1Impl5 = new PropertyReference1Impl(GiftTopActivityState.class, "schemeUrl", "getSchemeUrl()Lcom/bytedance/android/anya/SimpleProperty;", 0);
        Reflection.property1(propertyReference1Impl5);
        PropertyReference1Impl propertyReference1Impl6 = new PropertyReference1Impl(GiftTopActivityState.class, "backgroundImg", "getBackgroundImg()Lcom/bytedance/android/anya/SimpleProperty;", 0);
        Reflection.property1(propertyReference1Impl6);
        PropertyReference1Impl propertyReference1Impl7 = new PropertyReference1Impl(GiftTopActivityState.class, "currentPageName", "getCurrentPageName()Lcom/bytedance/android/anya/SimpleProperty;", 0);
        Reflection.property1(propertyReference1Impl7);
        PropertyReference1Impl propertyReference1Impl8 = new PropertyReference1Impl(GiftTopActivityState.class, "iconImage", "getIconImage()Lcom/bytedance/android/anya/SimpleProperty;", 0);
        Reflection.property1(propertyReference1Impl8);
        PropertyReference1Impl propertyReference1Impl9 = new PropertyReference1Impl(GiftTopActivityState.class, "progressBarData", "getProgressBarData()Lcom/bytedance/android/anya/SimpleProperty;", 0);
        Reflection.property1(propertyReference1Impl9);
        $$delegatedProperties = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3, propertyReference1Impl4, propertyReference1Impl5, propertyReference1Impl6, propertyReference1Impl7, propertyReference1Impl8, propertyReference1Impl9};
        Companion = new Companion();
        defaultImg = (IImageModel) ((FlexModel) C21248617yr.LIZLLL(IImageModel.class));
    }

    public GiftTopActivityState() {
        C21116717da c21116717da = new C21116717da(new C21117417dh("", this.propertyChangeCallback, this.propertyAddedCallback));
        KProperty<Object>[] kPropertyArr = $$delegatedProperties;
        this.title$delegate = c21116717da.LIZ(kPropertyArr[0]);
        IImageModel iImageModel = defaultImg;
        this.titleImg$delegate = new C21116717da(new C21117417dh(iImageModel, this.propertyChangeCallback, this.propertyAddedCallback)).LIZ(kPropertyArr[1]);
        this.text$delegate = new C21116717da(new C21117417dh("", this.propertyChangeCallback, this.propertyAddedCallback)).LIZ(kPropertyArr[2]);
        this.buttonText$delegate = new C21116717da(new C21117417dh("", this.propertyChangeCallback, this.propertyAddedCallback)).LIZ(kPropertyArr[3]);
        this.schemeUrl$delegate = new C21116717da(new C21117417dh("", this.propertyChangeCallback, this.propertyAddedCallback)).LIZ(kPropertyArr[4]);
        this.backgroundImg$delegate = new C21116717da(new C21117417dh(iImageModel, this.propertyChangeCallback, this.propertyAddedCallback)).LIZ(kPropertyArr[5]);
        this.currentPageName$delegate = new C21116717da(new C21117417dh("礼物", this.propertyChangeCallback, this.propertyAddedCallback)).LIZ(kPropertyArr[6]);
        this.iconImage$delegate = new C21116717da(new C21117417dh(iImageModel, this.propertyChangeCallback, this.propertyAddedCallback)).LIZ(kPropertyArr[7]);
        this.progressBarData$delegate = new C21116717da(new C21117417dh(new PageProgressBarData(false, 0.0f, 0), this.propertyChangeCallback, this.propertyAddedCallback)).LIZ(kPropertyArr[8]);
    }
}
