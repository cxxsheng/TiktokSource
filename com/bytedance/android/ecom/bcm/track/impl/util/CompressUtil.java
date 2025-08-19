package com.bytedance.android.ecom.bcm.track.impl.util;

import X.C14W9;
import X.C2302851EyG;
import X.C2303101Eyf;
import android.util.Base64;
import com.bytedance.android.bcm.api.model.BcmParams;
import com.bytedance.android.bcm.api.model.BcmRawChain;
import com.bytedance.android.bcm.impl.BcmRecorder;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.android.btm.api.inner.ALogger;
import com.bytedance.android.btm.api.model.BtmPageInfo;
import com.bytedance.android.btm.api.model.BufferBtm;
import com.bytedance.android.btm.api.model.PageFinder;
import com.bytedance.android.btm.impl.page.BufferQueue;
import com.bytedance.android.btm.impl.util.BtmFormatUtils;
import com.bytedance.android.ecom.bcm.track.impl.setting.Setting;
import com.tt.miniapphost.AppbrandHostConstants;
import java.io.BufferedWriter;
import java.io.ByteArrayOutputStream;
import java.io.OutputStreamWriter;
import java.io.Writer;
import java.nio.charset.Charset;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.zip.GZIPOutputStream;
import kotlin.io.CloseableKt;
import kotlin.jvm.internal.ALambdaS106S1300000_50;
import kotlin.jvm.internal.ALambdaS215S1100000_39;
import kotlin.jvm.internal.ALambdaS46S1400000_50;
import kotlin.jvm.internal.ALambdaS47S2000000_39;
import kotlin.jvm.internal.ALambdaS84S1300000_14;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes47.dex */
public final class CompressUtil {
    public static final /* synthetic */ int LIZ = 0;

    public static String LIZIZ(String str) {
        Throwable th = null;
        if (str == null) {
            return null;
        }
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        GZIPOutputStream gZIPOutputStream = new GZIPOutputStream(byteArrayOutputStream);
        Charset charsetForName = Charset.forName("UTF-8");
        Intrinsics.checkExpressionValueIsNotNull(charsetForName, "Charset.forName(\"UTF-8\")");
        Writer outputStreamWriter = new OutputStreamWriter(gZIPOutputStream, charsetForName);
        if (!(outputStreamWriter instanceof BufferedWriter)) {
            outputStreamWriter = new BufferedWriter(outputStreamWriter, 8192);
        }
        try {
            outputStreamWriter.write(str);
            CloseableKt.closeFinally(outputStreamWriter, null);
            byte[] byteArray = byteArrayOutputStream.toByteArray();
            Intrinsics.checkExpressionValueIsNotNull(byteArray, "bos.toByteArray()");
            String strEncodeToString = Base64.encodeToString(byteArray, 2);
            Intrinsics.checkExpressionValueIsNotNull(strEncodeToString, "Base64.encodeToString(bytes, Base64.NO_WRAP)");
            return strEncodeToString;
        } finally {
        }
    }

    public static void LIZ(BcmRawChain bcmRawChain, String str, Boolean bool, String str2) {
        String pageBtm;
        BcmRawChain.Item item;
        String btm;
        BcmParams bcmParams;
        BcmParams bcmParams2;
        String str3 = str2;
        if (str3 == null || str3.length() == 0) {
            str3 = Setting.LIZ.LIZJ().LIZIZ().get(StringsKt__StringsKt.removeSuffix(str, (CharSequence) "/"));
        }
        if (str3 != null && str3.length() != 0) {
            ALogger aLogger = ALogger.INSTANCE;
            Map<String, Object> map = null;
            aLogger.btm("Compressed_bcm_chain", false, new ALambdaS47S2000000_39(str3, str, 3));
            if (bcmRawChain.getList().size() > 0 && (btm = (item = bcmRawChain.getList().get(0)).getBtm()) != null && StringsKt__StringsKt.contains$default((CharSequence) btm, (CharSequence) ".c0.d0", false, 2, (Object) null)) {
                BufferBtm bufferBtmPeek = BufferQueue.LJII.peek();
                aLogger.btm("Compressed_bcm_chain", false, new ALambdaS215S1100000_39(bufferBtmPeek, str, 13));
                if (bufferBtmPeek != null) {
                    Regex regex = BtmFormatUtils.LIZ;
                    if (Intrinsics.areEqual(BtmFormatUtils.LIZIZ(bufferBtmPeek.getBtm()), BtmFormatUtils.LIZIZ(item.getBtm())) && Intrinsics.areEqual(bufferBtmPeek.getBtmShowId(), item.getBtmShowId())) {
                        item.setBtm(BtmFormatUtils.LJI(bufferBtmPeek.getBtm()));
                        aLogger.btm("Compressed_bcm_chain", false, new ALambdaS106S1300000_50(bufferBtmPeek, item, str, bcmRawChain, 0));
                        boolean z = BcmRecorder.LIZ;
                        C14W9 c14w9LJ = BcmRecorder.LJ(bufferBtmPeek.getBtm());
                        Map<String, Object> map2 = null;
                        aLogger.btm("Compressed_bcm_chain", false, new ALambdaS46S1400000_50(c14w9LJ, bufferBtmPeek, item, str, bcmRawChain, 1));
                        if (c14w9LJ != null) {
                            if (item.getContent() == null) {
                                item.LJ = new BcmRawChain.Item.Content();
                            }
                            BcmRawChain.Item.Content content = item.getContent();
                            if (content == null) {
                                Intrinsics.throwNpe();
                            }
                            BcmParams.Companion companion = BcmParams.Companion;
                            Map<String, ? extends BcmParams> map3 = c14w9LJ.LIZ;
                            if (map3 != null && (bcmParams2 = map3.get("ecom_entrance")) != null) {
                                map2 = bcmParams2.toMap();
                            }
                            content.LIZ = companion.fromMap(map2);
                            BcmRawChain.Item.Content content2 = item.getContent();
                            if (content2 == null) {
                                Intrinsics.throwNpe();
                            }
                            Map<String, ? extends BcmParams> map4 = c14w9LJ.LIZIZ;
                            if (map4 != null && (bcmParams = map4.get("ecom_entrance")) != null) {
                                map = bcmParams.toMap();
                            }
                            content2.LIZIZ = companion.fromMap(map);
                            bcmRawChain.getList().set(0, C2303101Eyf.LIZ(item));
                        }
                    } else {
                        aLogger.btm("Compressed_bcm_chain", false, new ALambdaS84S1300000_14(bufferBtmPeek, item, str, bcmRawChain, 2));
                    }
                }
            }
            List<BcmRawChain.Item> list = bcmRawChain.getList();
            BcmRawChain.Item item2 = new BcmRawChain.Item();
            item2.setBtm(str3);
            list.add(0, item2);
            return;
        }
        if (!Intrinsics.areEqual(bool, Boolean.TRUE)) {
            return;
        }
        BtmSDK btmSDK = BtmSDK.INSTANCE;
        Object lastCreatedPage = btmSDK.getLastCreatedPage();
        if (lastCreatedPage == null) {
            lastCreatedPage = btmSDK.getCurrentResumedPage();
        }
        BtmPageInfo btmPageInfo = btmSDK.getBtmPageInfo(PageFinder.via(lastCreatedPage));
        if (btmPageInfo == null || (pageBtm = btmPageInfo.getPageBtm()) == null) {
            pageBtm = "";
        }
        HashMap map5 = new HashMap();
        map5.put("message", "prefetch请求不在prefetch url-btm配置白名单，且没有传prefetch-btm参数，会导致bcm_chain缺失节点，营销算价错误");
        map5.put(AppbrandHostConstants.Schema_RESERVED_FIELD.PATH, str);
        map5.put("btm", pageBtm);
        C2302851EyG.LIZ(6008, pageBtm, map5);
    }
}
