package com.bytedance.android.ec.model.response;

import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.android.tools.pbadapter.annotation.IgnoreProtoFieldCheck;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes47.dex */
public class ECHotAtmosphere implements Serializable {
    public int afterTextIconResId;
    public String auctionType;

    @SerializedName("bg_color")
    public String bgColor;

    @SerializedName("bg_colors")
    public List<String> bgColors;
    public int[] bgColorsCacheList;

    @SerializedName("border_color")
    public String borderColor;

    @SerializedName("border_colors")
    public List<String> borderColors;
    public int[] borderColorsCacheList;

    @IgnoreProtoFieldCheck
    @SerializedName("delay")
    public int delay;

    @SerializedName("img")
    public String img;

    @SerializedName("left_margin")
    public int leftMargin;
    public int localCacheNum = Integer.MIN_VALUE;

    @SerializedName("num")
    public String num;

    @Expose
    public String prefix;

    @SerializedName("top_img")
    public String topImg;

    @SerializedName("type")
    public int type;

    @SerializedName("ui_type")
    public int uiType;

    public ECHotAtmosphere copy() {
        ECHotAtmosphere eCHotAtmosphere = new ECHotAtmosphere();
        copyTo(eCHotAtmosphere);
        return eCHotAtmosphere;
    }

    public int[] getCacheBgColors() {
        if (this.bgColorsCacheList == null) {
            this.bgColorsCacheList = parseColors(this.bgColors);
        }
        return this.bgColorsCacheList;
    }

    public int[] getCacheBorderColors() {
        if (this.borderColorsCacheList == null) {
            this.borderColorsCacheList = parseColors(this.borderColors);
        }
        return this.borderColorsCacheList;
    }

    public String getTypeStr() {
        int i = this.type;
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    if (i != 4) {
                        return "";
                    }
                    return "good_comment";
                }
                return "sale_rank";
            }
            return "hot_sale";
        }
        return "inventory";
    }

    public int getNumInt() {
        if (this.localCacheNum == Integer.MIN_VALUE) {
            try {
                this.localCacheNum = Integer.parseInt(this.num);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.e.mo.res4.ech11", "gnum1int3", "java/lang/Exception", ProfileManager.VERSION);
                this.localCacheNum = 0;
            }
        }
        return this.localCacheNum;
    }

    public boolean isEquals(ECHotAtmosphere eCHotAtmosphere) {
        if (eCHotAtmosphere != null && eCHotAtmosphere.type == this.type && TextUtils.equals(this.num, eCHotAtmosphere.num) && eCHotAtmosphere.uiType == this.uiType) {
            return true;
        }
        return false;
    }

    public ECHotAtmosphere copyTo(ECHotAtmosphere eCHotAtmosphere) {
        eCHotAtmosphere.img = this.img;
        eCHotAtmosphere.type = this.type;
        eCHotAtmosphere.num = this.num;
        eCHotAtmosphere.delay = this.delay;
        eCHotAtmosphere.leftMargin = this.leftMargin;
        eCHotAtmosphere.uiType = this.uiType;
        eCHotAtmosphere.borderColor = this.borderColor;
        eCHotAtmosphere.bgColor = this.bgColor;
        eCHotAtmosphere.bgColors = this.bgColors;
        eCHotAtmosphere.borderColors = this.borderColors;
        eCHotAtmosphere.topImg = this.topImg;
        eCHotAtmosphere.auctionType = this.auctionType;
        eCHotAtmosphere.afterTextIconResId = this.afterTextIconResId;
        return eCHotAtmosphere;
    }

    private int[] parseColors(List<String> list) {
        ArrayList arrayList = new ArrayList(3);
        if (list != null) {
            Iterator<String> it = list.iterator();
            while (it.hasNext()) {
                try {
                    arrayList.add(Integer.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(it.next())));
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.a.e.mo.res4.ech11", "pacol16", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
        }
        int[] iArr = new int[arrayList.size()];
        for (int i = 0; i < arrayList.size(); i++) {
            iArr[i] = ((Integer) arrayList.get(i)).intValue();
        }
        return iArr;
    }
}
