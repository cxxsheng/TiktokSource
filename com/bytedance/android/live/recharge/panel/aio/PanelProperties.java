package com.bytedance.android.live.recharge.panel.aio;

import X.InterfaceC2401701ItJ;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes39.dex */
public final class PanelProperties implements InterfaceC2401701ItJ {

    @SerializedName("custom_price")
    public Long customPrice;

    @SerializedName("is_combined_pay_selected")
    public Boolean isCombinedPaySelected;

    @SerializedName("is_hide_panel")
    public Boolean isHidePanel;

    @SerializedName("is_recharge_agreement_accepted")
    public Boolean isRechargeAgreementAccepted;

    @SerializedName("is_show_center_loading")
    public Boolean isShowCenterLoading;

    @SerializedName("panel_mode")
    public int panelMode;

    public final PanelProperties copy(Boolean bool, Boolean bool2, Long l, Boolean bool3, Boolean bool4, int i) {
        return new PanelProperties(bool, bool2, l, bool3, bool4, i);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PanelProperties)) {
            return false;
        }
        PanelProperties panelProperties = (PanelProperties) obj;
        return Intrinsics.areEqual(this.isRechargeAgreementAccepted, panelProperties.isRechargeAgreementAccepted) && Intrinsics.areEqual(this.isCombinedPaySelected, panelProperties.isCombinedPaySelected) && Intrinsics.areEqual(this.customPrice, panelProperties.customPrice) && Intrinsics.areEqual(this.isShowCenterLoading, panelProperties.isShowCenterLoading) && Intrinsics.areEqual(this.isHidePanel, panelProperties.isHidePanel) && this.panelMode == panelProperties.panelMode;
    }

    public int hashCode() {
        Boolean bool = this.isRechargeAgreementAccepted;
        int iHashCode = (bool == null ? 0 : bool.hashCode()) * 31;
        Boolean bool2 = this.isCombinedPaySelected;
        int iHashCode2 = (iHashCode + (bool2 == null ? 0 : bool2.hashCode())) * 31;
        Long l = this.customPrice;
        int iHashCode3 = (iHashCode2 + (l == null ? 0 : l.hashCode())) * 31;
        Boolean bool3 = this.isShowCenterLoading;
        int iHashCode4 = (iHashCode3 + (bool3 == null ? 0 : bool3.hashCode())) * 31;
        Boolean bool4 = this.isHidePanel;
        return ((iHashCode4 + (bool4 != null ? bool4.hashCode() : 0)) * 31) + this.panelMode;
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PanelProperties(isRechargeAgreementAccepted=");
        sb.append(this.isRechargeAgreementAccepted);
        sb.append(", isCombinedPaySelected=");
        sb.append(this.isCombinedPaySelected);
        sb.append(", customPrice=");
        sb.append(this.customPrice);
        sb.append(", isShowCenterLoading=");
        sb.append(this.isShowCenterLoading);
        sb.append(", isHidePanel=");
        sb.append(this.isHidePanel);
        sb.append(", panelMode=");
        sb.append(this.panelMode);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    @Override // X.InterfaceC2401701ItJ
    public Long getCustomPrice() {
        return this.customPrice;
    }

    @Override // X.InterfaceC2401701ItJ
    public int getPanelMode() {
        return this.panelMode;
    }

    @Override // X.InterfaceC2401701ItJ
    public Boolean isCombinedPaySelected() {
        return this.isCombinedPaySelected;
    }

    @Override // X.InterfaceC2401701ItJ
    public Boolean isHidePanel() {
        return this.isHidePanel;
    }

    @Override // X.InterfaceC2401701ItJ
    public Boolean isRechargeAgreementAccepted() {
        return this.isRechargeAgreementAccepted;
    }

    @Override // X.InterfaceC2401701ItJ
    public Boolean isShowCenterLoading() {
        return this.isShowCenterLoading;
    }

    public PanelProperties() {
        this(null, null, null, null, null, PanelMode.NORMAL_MODE.getMode());
    }

    @Override // X.InterfaceC2401701ItJ
    public void setCombinedPaySelected(Boolean bool) {
        this.isCombinedPaySelected = bool;
    }

    @Override // X.InterfaceC2401701ItJ
    public void setCustomPrice(Long l) {
        this.customPrice = l;
    }

    @Override // X.InterfaceC2401701ItJ
    public void setHidePanel(Boolean bool) {
        this.isHidePanel = bool;
    }

    @Override // X.InterfaceC2401701ItJ
    public void setPanelMode(int i) {
        this.panelMode = i;
    }

    @Override // X.InterfaceC2401701ItJ
    public void setRechargeAgreementAccepted(Boolean bool) {
        this.isRechargeAgreementAccepted = bool;
    }

    @Override // X.InterfaceC2401701ItJ
    public void setShowCenterLoading(Boolean bool) {
        this.isShowCenterLoading = bool;
    }

    public PanelProperties(Boolean bool, Boolean bool2, Long l, Boolean bool3, Boolean bool4, int i) {
        this.isRechargeAgreementAccepted = bool;
        this.isCombinedPaySelected = bool2;
        this.customPrice = l;
        this.isShowCenterLoading = bool3;
        this.isHidePanel = bool4;
        this.panelMode = i;
    }
}
