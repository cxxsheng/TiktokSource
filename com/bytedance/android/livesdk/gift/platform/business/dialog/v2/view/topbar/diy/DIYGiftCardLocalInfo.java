package com.bytedance.android.livesdk.gift.platform.business.dialog.v2.view.topbar.diy;

import X.C1651930syq;
import X.C1652460szh;
import X.C1652470szi;
import X.C1652800t0F;
import X.C21223317um;
import X.InterfaceC21248217yn;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.livesdk.gift.model.CardLockInfo;
import com.bytedance.android.livesdk.gift.model.ComboHintInfo;
import com.bytedance.android.livesdk.gift.model.DIYGiftCardInfo;
import com.bytedance.android.livesdk.gift.model.IGiftTextInfo;
import com.bytedance.android.livesdk.gift.model.PluginInfo;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.NotImplementedError;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes27.dex */
public final class DIYGiftCardLocalInfo implements DIYGiftCardInfo {
    public static final C1652800t0F Companion = new Object() { // from class: X.0t0F
    };
    public final int cardType;
    public final ComboHintInfo comboHintInfo;
    public long configId;
    public final Map<Integer, IGiftTextInfo> defaultGiftTextMap;
    public final IImageModel dynamicGiftIcon;
    public long endTime;

    @SerializedName("gift_cell_frame")
    public C1652460szh giftCellFrame;
    public IImageModel giftCellIcon;
    public IImageModel giftDescribeImg;
    public final int giftSelectedStyle;

    @SerializedName("gift_toolbar_frame")
    public C1652470szi giftToolbarFrame;
    public IImageModel iconImg;
    public boolean isNewCard;

    @SerializedName("is_recommend")
    public boolean isRecommend;
    public String labelText;
    public CardLockInfo lockInfo;
    public final boolean notCache;
    public boolean showRemindDot;
    public long startTime;
    public IImageModel statusIconImg;
    public long totalDiamonds;
    public long updateTime;

    @SerializedName("image_url")
    public String localIconBitmap = "";
    public String mainText = "";
    public String subText = "";
    public List<? extends PluginInfo> pluginsFlex = new ArrayList();
    public String mainTextAfterSend = "";
    public String cardName = "";
    public Map<Integer, Long> pageTypeToDefaultChoseActionMap = MapsKt__MapsKt.emptyMap();
    public String configIdStr = "0";
    public final String sendButtonText = "";

    @Override // com.bytedance.android.livesdk.gift.model.DIYGiftCardInfo, com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    public <R extends InterfaceC21248217yn<DIYGiftCardInfo>> R castToOrNull(Class<R> type) {
        Intrinsics.checkNotNullParameter(type, "type");
        return null;
    }

    @Override // com.bytedance.android.livesdk.gift.model.DIYGiftCardInfo
    public String getCardName() {
        return this.cardName;
    }

    @Override // com.bytedance.android.livesdk.gift.model.DIYGiftCardInfo
    public int getCardType() {
        return this.cardType;
    }

    @Override // com.bytedance.android.livesdk.gift.model.DIYGiftCardInfo
    public ComboHintInfo getComboHintInfo() {
        return this.comboHintInfo;
    }

    @Override // com.bytedance.android.livesdk.gift.model.DIYGiftCardInfo
    public long getConfigId() {
        return this.configId;
    }

    @Override // com.bytedance.android.livesdk.gift.model.DIYGiftCardInfo
    public String getConfigIdStr() {
        return this.configIdStr;
    }

    @Override // com.bytedance.android.livesdk.gift.model.DIYGiftCardInfo
    public Map<Integer, IGiftTextInfo> getDefaultGiftTextMap() {
        return this.defaultGiftTextMap;
    }

    @Override // com.bytedance.android.livesdk.gift.model.DIYGiftCardInfo
    public IImageModel getDynamicGiftIcon() {
        return this.dynamicGiftIcon;
    }

    @Override // com.bytedance.android.livesdk.gift.model.DIYGiftCardInfo
    public long getEndTime() {
        return this.endTime;
    }

    public final C1652460szh getGiftCellFrame() {
        return this.giftCellFrame;
    }

    @Override // com.bytedance.android.livesdk.gift.model.DIYGiftCardInfo
    public IImageModel getGiftCellIcon() {
        return this.giftCellIcon;
    }

    @Override // com.bytedance.android.livesdk.gift.model.DIYGiftCardInfo
    public IImageModel getGiftDescribeImg() {
        return this.giftDescribeImg;
    }

    @Override // com.bytedance.android.livesdk.gift.model.DIYGiftCardInfo
    public int getGiftSelectedStyle() {
        return this.giftSelectedStyle;
    }

    public final C1652470szi getGiftToolbarFrame() {
        return this.giftToolbarFrame;
    }

    @Override // com.bytedance.android.livesdk.gift.model.DIYGiftCardInfo
    public IImageModel getIconImg() {
        return this.iconImg;
    }

    @Override // com.bytedance.android.livesdk.gift.model.DIYGiftCardInfo
    public String getLabelText() {
        return this.labelText;
    }

    public final String getLocalIconBitmap() {
        return this.localIconBitmap;
    }

    @Override // com.bytedance.android.livesdk.gift.model.DIYGiftCardInfo
    public CardLockInfo getLockInfo() {
        return this.lockInfo;
    }

    @Override // com.bytedance.android.livesdk.gift.model.DIYGiftCardInfo
    public String getMainText() {
        return this.mainText;
    }

    @Override // com.bytedance.android.livesdk.gift.model.DIYGiftCardInfo
    public String getMainTextAfterSend() {
        return this.mainTextAfterSend;
    }

    @Override // com.bytedance.android.livesdk.gift.model.DIYGiftCardInfo
    public boolean getNotCache() {
        return this.notCache;
    }

    @Override // com.bytedance.android.livesdk.gift.model.DIYGiftCardInfo
    public Map<Integer, Long> getPageTypeToDefaultChoseActionMap() {
        return this.pageTypeToDefaultChoseActionMap;
    }

    @Override // com.bytedance.android.livesdk.gift.model.DIYGiftCardInfo
    public List<PluginInfo> getPluginsFlex() {
        return this.pluginsFlex;
    }

    @Override // com.bytedance.android.livesdk.gift.model.DIYGiftCardInfo
    public String getSendButtonText() {
        return this.sendButtonText;
    }

    @Override // com.bytedance.android.livesdk.gift.model.DIYGiftCardInfo
    public boolean getShowRemindDot() {
        return this.showRemindDot;
    }

    @Override // com.bytedance.android.livesdk.gift.model.DIYGiftCardInfo
    public long getStartTime() {
        return this.startTime;
    }

    @Override // com.bytedance.android.livesdk.gift.model.DIYGiftCardInfo
    public IImageModel getStatusIconImg() {
        return this.statusIconImg;
    }

    @Override // com.bytedance.android.livesdk.gift.model.DIYGiftCardInfo
    public String getSubText() {
        return this.subText;
    }

    @Override // com.bytedance.android.livesdk.gift.model.DIYGiftCardInfo
    public long getTotalDiamonds() {
        return this.totalDiamonds;
    }

    @Override // com.bytedance.android.livesdk.gift.model.DIYGiftCardInfo
    public long getUpdateTime() {
        return this.updateTime;
    }

    public final boolean isNewCard() {
        return this.isNewCard;
    }

    public final boolean isRecommend() {
        return this.isRecommend;
    }

    public final String convertToString() throws JSONException {
        JSONObject jSONObject;
        JSONObject jSONObject2;
        JSONObject jSONObject3 = new JSONObject();
        jSONObject3.put("main_text", getMainText());
        jSONObject3.put("sub_text", getSubText());
        jSONObject3.put("plugins", C1651930syq.LIZ(1, C1651930syq.LJFF(this)));
        jSONObject3.put("total_diamonds", getTotalDiamonds());
        jSONObject3.put("image_url", this.localIconBitmap);
        C1652470szi c1652470szi = this.giftToolbarFrame;
        if (c1652470szi == null || (jSONObject = convertToJSONObject(c1652470szi)) == null) {
            jSONObject = new JSONObject();
        }
        jSONObject3.put("gift_toolbar_frame", jSONObject);
        C1652460szh c1652460szh = this.giftCellFrame;
        if (c1652460szh == null || (jSONObject2 = convertToJSONObject(c1652460szh)) == null) {
            jSONObject2 = new JSONObject();
        }
        jSONObject3.put("gift_cell_frame", jSONObject2);
        jSONObject3.put("is_recommend", this.isRecommend ? 1 : 0);
        jSONObject3.put("main_text_after_send", getMainTextAfterSend());
        jSONObject3.put("is_new_card", this.isNewCard);
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject3);
        Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "toString(...)");
        return strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
    }

    @Override // com.bytedance.android.livesdk.gift.model.DIYGiftCardInfo
    public void setCardName(String str) {
        this.cardName = str;
    }

    @Override // com.bytedance.android.livesdk.gift.model.DIYGiftCardInfo
    public void setConfigId(long j) {
        this.configId = j;
    }

    @Override // com.bytedance.android.livesdk.gift.model.DIYGiftCardInfo
    public void setConfigIdStr(String str) {
        this.configIdStr = str;
    }

    @Override // com.bytedance.android.livesdk.gift.model.DIYGiftCardInfo
    public void setEndTime(long j) {
        this.endTime = j;
    }

    public final void setGiftCellFrame(C1652460szh c1652460szh) {
        this.giftCellFrame = c1652460szh;
    }

    @Override // com.bytedance.android.livesdk.gift.model.DIYGiftCardInfo
    public void setGiftCellIcon(IImageModel iImageModel) {
        this.giftCellIcon = iImageModel;
    }

    @Override // com.bytedance.android.livesdk.gift.model.DIYGiftCardInfo
    public void setGiftDescribeImg(IImageModel iImageModel) {
        this.giftDescribeImg = iImageModel;
    }

    public final void setGiftToolbarFrame(C1652470szi c1652470szi) {
        this.giftToolbarFrame = c1652470szi;
    }

    @Override // com.bytedance.android.livesdk.gift.model.DIYGiftCardInfo
    public void setIconImg(IImageModel iImageModel) {
        this.iconImg = iImageModel;
    }

    @Override // com.bytedance.android.livesdk.gift.model.DIYGiftCardInfo
    public void setLabelText(String str) {
        this.labelText = str;
    }

    public final void setLocalIconBitmap(String str) {
        this.localIconBitmap = str;
    }

    @Override // com.bytedance.android.livesdk.gift.model.DIYGiftCardInfo
    public void setLockInfo(CardLockInfo cardLockInfo) {
        this.lockInfo = cardLockInfo;
    }

    @Override // com.bytedance.android.livesdk.gift.model.DIYGiftCardInfo
    public void setMainTextAfterSend(String str) {
        this.mainTextAfterSend = str;
    }

    public final void setNewCard(boolean z) {
        this.isNewCard = z;
    }

    public final void setRecommend(boolean z) {
        this.isRecommend = z;
    }

    @Override // com.bytedance.android.livesdk.gift.model.DIYGiftCardInfo
    public void setShowRemindDot(boolean z) {
        this.showRemindDot = z;
    }

    @Override // com.bytedance.android.livesdk.gift.model.DIYGiftCardInfo
    public void setStartTime(long j) {
        this.startTime = j;
    }

    @Override // com.bytedance.android.livesdk.gift.model.DIYGiftCardInfo
    public void setStatusIconImg(IImageModel iImageModel) {
        this.statusIconImg = iImageModel;
    }

    @Override // com.bytedance.android.livesdk.gift.model.DIYGiftCardInfo
    public void setTotalDiamonds(long j) {
        this.totalDiamonds = j;
    }

    @Override // com.bytedance.android.livesdk.gift.model.DIYGiftCardInfo
    public void setUpdateTime(long j) {
        this.updateTime = j;
    }

    @Override // com.bytedance.android.livesdk.gift.model.DIYGiftCardInfo
    public void setMainText(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.mainText = str;
    }

    @Override // com.bytedance.android.livesdk.gift.model.DIYGiftCardInfo
    public void setPageTypeToDefaultChoseActionMap(Map<Integer, Long> map) {
        Intrinsics.checkNotNullParameter(map, "<set-?>");
        this.pageTypeToDefaultChoseActionMap = map;
    }

    @Override // com.bytedance.android.livesdk.gift.model.DIYGiftCardInfo
    public void setPluginsFlex(List<? extends PluginInfo> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.pluginsFlex = list;
    }

    @Override // com.bytedance.android.livesdk.gift.model.DIYGiftCardInfo
    public void setSubText(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.subText = str;
    }

    @Override // com.bytedance.android.livesdk.gift.model.DIYGiftCardInfo, com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    public <R extends InterfaceC21248217yn<DIYGiftCardInfo>> R castTo(Class<R> type) {
        Intrinsics.checkNotNullParameter(type, "type");
        throw new NotImplementedError(null, 1, null);
    }

    public final JSONObject convertToJSONObject(C1652460szh c1652460szh) {
        Intrinsics.checkNotNullParameter(c1652460szh, "<this>");
        return convertFrame(c1652460szh.LIZJ(), c1652460szh.LIZLLL(), c1652460szh.LIZIZ(), c1652460szh.LIZ());
    }

    public final JSONObject convertToJSONObject(C1652470szi c1652470szi) {
        Intrinsics.checkNotNullParameter(c1652470szi, "<this>");
        return convertFrame(c1652470szi.LIZJ(), c1652470szi.LIZLLL(), c1652470szi.LIZIZ(), c1652470szi.LIZ());
    }

    public final void convertFromString(String str) {
        if (str != null) {
            boolean z = true;
            if (!TextUtils.isEmpty(str)) {
                try {
                    JSONObject jSONObject = new JSONObject(str);
                    String string = JSONObjectProtectorUtils.getString(jSONObject, "main_text");
                    Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                    setMainText(string);
                    String string2 = JSONObjectProtectorUtils.getString(jSONObject, "sub_text");
                    Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
                    setSubText(string2);
                    setPluginsFlex(CollectionsKt___CollectionsKt.toList(C1651930syq.LIZJ(new JSONArray(JSONObjectProtectorUtils.getString(jSONObject, "plugins")))));
                    setTotalDiamonds(JSONObjectProtectorUtils.getLong(jSONObject, "total_diamonds"));
                    this.localIconBitmap = JSONObjectProtectorUtils.getString(jSONObject, "image_url");
                    C1652470szi c1652470szi = new C1652470szi();
                    this.giftToolbarFrame = c1652470szi;
                    JSONObject jSONObject2 = JSONObjectProtectorUtils.getJSONObject(jSONObject, "gift_toolbar_frame");
                    Intrinsics.checkNotNullExpressionValue(jSONObject2, "getJSONObject(...)");
                    convertToFrame(c1652470szi, jSONObject2);
                    C1652460szh c1652460szh = new C1652460szh();
                    this.giftCellFrame = c1652460szh;
                    JSONObject jSONObject3 = JSONObjectProtectorUtils.getJSONObject(jSONObject, "gift_cell_frame");
                    Intrinsics.checkNotNullExpressionValue(jSONObject3, "getJSONObject(...)");
                    convertToFrame(c1652460szh, jSONObject3);
                    if (JSONObjectProtectorUtils.getInt(jSONObject, "is_recommend") <= 0) {
                        z = false;
                    }
                    this.isRecommend = z;
                    setMainTextAfterSend(JSONObjectProtectorUtils.getString(jSONObject, "main_text_after_send"));
                    try {
                        this.isNewCard = JSONObjectProtectorUtils.getBoolean(jSONObject, "is_new_card");
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.b.a.li.gi.pla.bu.di.v2.v.top2.diy1.diy2", "con1fstr", "java/lang/Exception", ProfileManager.VERSION);
                        this.isNewCard = false;
                        C21223317um.LIZJ(4, "DIYGiftCardLocalInfo", "isOldCard", null);
                    }
                } catch (Exception e2) {
                    CatcherTrace.reportThrowable(e2, "c.b.a.li.gi.pla.bu.di.v2.v.top2.diy1.diy2", "con1fstr", "java/lang/Exception", ProfileManager.VERSION);
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("convertFromString exception: ");
                    sb.append(e2.getMessage());
                    sb.append(" string: ");
                    sb.append(str);
                    C21223317um.LIZJ(4, "DIYGiftCardLocalInfo", StringBuilderCache.release(sb), null);
                }
            }
        }
    }

    public final void convertToFrame(C1652470szi c1652470szi, JSONObject source) {
        Intrinsics.checkNotNullParameter(c1652470szi, "<this>");
        Intrinsics.checkNotNullParameter(source, "source");
        try {
            c1652470szi.LJI(Float.valueOf((float) JSONObjectProtectorUtils.getDouble(source, "x")));
            c1652470szi.LJII(Float.valueOf((float) JSONObjectProtectorUtils.getDouble(source, "y")));
            c1652470szi.LJFF(Float.valueOf((float) JSONObjectProtectorUtils.getDouble(source, "width")));
            c1652470szi.LJ(Float.valueOf((float) JSONObjectProtectorUtils.getDouble(source, "height")));
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.gi.pla.bu.di.v2.v.top2.diy1.diy2", "con1tfra", "java/lang/Exception", ProfileManager.VERSION);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("toolbar frame convertToFrame exception: ");
            sb.append(e.getMessage());
            sb.append(" source: ");
            sb.append(source);
            C21223317um.LIZJ(4, "DIYGiftCardLocalInfo", StringBuilderCache.release(sb), null);
        }
    }

    public final void convertToFrame(C1652460szh c1652460szh, JSONObject source) {
        Intrinsics.checkNotNullParameter(c1652460szh, "<this>");
        Intrinsics.checkNotNullParameter(source, "source");
        try {
            c1652460szh.LJI(Float.valueOf((float) JSONObjectProtectorUtils.getDouble(source, "x")));
            c1652460szh.LJII(Float.valueOf((float) JSONObjectProtectorUtils.getDouble(source, "y")));
            c1652460szh.LJFF(Float.valueOf((float) JSONObjectProtectorUtils.getDouble(source, "width")));
            c1652460szh.LJ(Float.valueOf((float) JSONObjectProtectorUtils.getDouble(source, "height")));
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.gi.pla.bu.di.v2.v.top2.diy1.diy2", "con1tfra", "java/lang/Exception", ProfileManager.VERSION);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("cell frame convertToFrame exception: ");
            sb.append(e.getMessage());
            sb.append(" source: ");
            sb.append(source);
            C21223317um.LIZJ(4, "DIYGiftCardLocalInfo", StringBuilderCache.release(sb), null);
        }
    }

    private final JSONObject convertFrame(Float f, Float f2, Float f3, Float f4) throws JSONException {
        float fFloatValue;
        float fFloatValue2;
        float fFloatValue3;
        JSONObject jSONObject = new JSONObject();
        float fFloatValue4 = 0.0f;
        if (f != null) {
            fFloatValue = f.floatValue();
        } else {
            fFloatValue = 0.0f;
        }
        jSONObject.put("x", Float.valueOf(fFloatValue));
        if (f2 != null) {
            fFloatValue2 = f2.floatValue();
        } else {
            fFloatValue2 = 0.0f;
        }
        jSONObject.put("y", Float.valueOf(fFloatValue2));
        if (f3 != null) {
            fFloatValue3 = f3.floatValue();
        } else {
            fFloatValue3 = 0.0f;
        }
        jSONObject.put("width", Float.valueOf(fFloatValue3));
        if (f4 != null) {
            fFloatValue4 = f4.floatValue();
        }
        jSONObject.put("height", Float.valueOf(fFloatValue4));
        return jSONObject;
    }
}
