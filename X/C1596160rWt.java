package X;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.text.Spannable;
import android.text.SpannableString;
import android.text.TextUtils;
import android.text.style.AbsoluteSizeSpan;
import android.text.style.ForegroundColorSpan;
import android.text.style.StyleSpan;
import com.GlobalProxyLancet;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.live.base.model.message.IText;
import com.bytedance.android.live.base.model.message.ITextFormat;
import com.bytedance.android.live.base.model.message.ITextPiece;
import com.bytedance.android.live.base.model.message.ITextPieceGift;
import com.bytedance.android.live.base.model.message.ITextPieceImage;
import com.bytedance.android.live.base.model.message.ITextPiecePatternRef;
import com.bytedance.android.live.base.model.message.ITextPieceUser;
import com.bytedance.android.live.base.model.message.PieceType;
import com.bytedance.android.live.core.setting.SettingKey;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.interactivity.service.textrender.inject.IGiftImageGetter;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.Lists;
import com.bytedance.common.utility.collection.CollectionUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import java.io.PrintWriter;
import java.io.StringWriter;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* renamed from: X.0rWt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1596160rWt {
    public static final Spannable LIZ = new SpannableString("");
    public static final C1587540rIz LIZIZ;

    static {
        C1587540rIz c1587540rIz = new C1587540rIz();
        c1587540rIz.LIZIZ = C1621630sBy.LJ(R.color.__res_0x7f06232a);
        c1587540rIz.LIZ = C1621630sBy.LJ(R.color.__res_0x7f062329);
        c1587540rIz.LIZJ = C1621630sBy.LJ(R.color.__res_0x7f062328);
        c1587540rIz.LJ = C1621630sBy.LJ(R.color.__res_0x7f062329);
        c1587540rIz.LJI = "";
        c1587540rIz.LJIIIZ = false;
        LIZIZ = c1587540rIz;
    }

    public static C1587540rIz LIZJ() {
        if (new SettingKey<Boolean>() { // from class: com.bytedance.android.livesdk.LiveConfigSettingKeysCollection$LIVE_USE_SINGLE_DEFAULT_PARSE_CONFIG
            {
                Boolean bool = Boolean.FALSE;
            }
        }.getValue().booleanValue()) {
            return LIZIZ;
        }
        C1587540rIz c1587540rIz = new C1587540rIz();
        c1587540rIz.LIZIZ = C1621630sBy.LJ(R.color.__res_0x7f06232a);
        c1587540rIz.LIZ = C1621630sBy.LJ(R.color.__res_0x7f062329);
        c1587540rIz.LIZJ = C1621630sBy.LJ(R.color.__res_0x7f062328);
        c1587540rIz.LJ = C1621630sBy.LJ(R.color.__res_0x7f062329);
        c1587540rIz.LJI = "";
        c1587540rIz.LJIIIZ = false;
        return c1587540rIz;
    }

    public static CharSequence LJIIJJI(IText iText) {
        String defaultPattern = "";
        if (iText != null && TextUtils.isEmpty("")) {
            defaultPattern = iText.getDefaultPattern();
        }
        return LJI(defaultPattern, iText, LIZJ()).LIZ;
    }

    public static boolean LJ(ITextPieceImage iTextPieceImage) {
        if (iTextPieceImage != null && iTextPieceImage.getImageModel() != null) {
            return !TextUtils.isEmpty(((InterfaceC1604770rkm) ServiceManager.getService(InterfaceC1604770rkm.class)).LJJL(iTextPieceImage.getImageModel()));
        }
        return false;
    }

    public static List<IImageModel> LIZLLL(IText iText) {
        ArrayList arrayList = new ArrayList();
        if (iText != null && iText.getPieces() != null && !iText.getPieces().isEmpty()) {
            for (ITextPiece iTextPiece : iText.getPieces()) {
                if (iTextPiece != null && iTextPiece.getImageValue() != null && iTextPiece.getImageValue().getImageModel() != null && !Lists.isEmpty(iTextPiece.getImageValue().getImageModel().getUrls())) {
                    arrayList.add(iTextPiece.getImageValue().getImageModel());
                }
            }
        }
        return arrayList;
    }

    public static Spannable LJIIIIZZ(String str, IText iText) {
        return LJI(str, iText, LIZJ()).LIZ;
    }

    public static C1588290rKC LJFF(IText iText, C1587540rIz c1587540rIz) {
        String defaultPattern = "";
        if (iText != null && TextUtils.isEmpty("")) {
            defaultPattern = iText.getDefaultPattern();
        }
        return LJI(defaultPattern, iText, c1587540rIz);
    }

    public static String LJIIJ(ITextPiece iTextPiece, C1587540rIz c1587540rIz) {
        boolean z;
        if (iTextPiece == null) {
            return null;
        }
        int type = iTextPiece.getType();
        if (type == PieceType.STRING.getPieceType()) {
            return iTextPiece.getStringValue();
        }
        String strLJJIII = "";
        if (type == PieceType.USER.getPieceType()) {
            ITextPieceUser userValue = iTextPiece.getUserValue();
            if (userValue == null || userValue.getUser() == null) {
                return null;
            }
            if (userValue.isWithColon()) {
                strLJJIII = "：";
            }
            if (!TextUtils.isEmpty(c1587540rIz.LJI) && !"0".equals(c1587540rIz.LJI) && TextUtils.equals(String.valueOf(c1587540rIz.LJI), userValue.getUser().getIdString())) {
                z = true;
            } else {
                z = false;
            }
            if (c1587540rIz.LJIIIZ && z) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append(C1621630sBy.LJJIII(R.string.__res_0x7f1193d3));
                sb.append(strLJJIII);
                return StringBuilderCache.release(sb);
            }
            if (c1587540rIz.LJIIJ && !TextUtils.isEmpty(userValue.getUser().getSafeNicName())) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append(userValue.getUser().getSafeNicName());
                sb2.append(strLJJIII);
                return StringBuilderCache.release(sb2);
            }
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append(C1587960rJf.LIZIZ(userValue.getUser()));
            sb3.append(strLJJIII);
            return StringBuilderCache.release(sb3);
        }
        if (type == PieceType.GIFT.getPieceType()) {
            ITextPieceGift giftValue = iTextPiece.getGiftValue();
            if (giftValue == null) {
                return null;
            }
            if (giftValue.getNameRef() != null && giftValue.getNameRef().getKey() != null) {
                if (TextUtils.isEmpty("")) {
                    strLJJIII = giftValue.getNameRef().getDefaultPattern();
                }
                if (TextUtils.isEmpty(strLJJIII)) {
                    strLJJIII = C1621630sBy.LJJIII(R.string.__res_0x7f11a16a);
                }
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append(strLJJIII);
                sb4.append(" . ");
                return StringBuilderCache.release(sb4);
            }
            StringBuilder sb5 = StringBuilderCache.get();
            sb5.append(C1621630sBy.LJJIII(R.string.__res_0x7f11a16a));
            sb5.append(" . ");
            return StringBuilderCache.release(sb5);
        }
        if (iTextPiece.getType() == PieceType.HEART.getPieceType()) {
            return " ";
        }
        if (type == PieceType.PATTERN_REF.getPieceType()) {
            ITextPiecePatternRef patternRefValue = iTextPiece.getPatternRefValue();
            if (patternRefValue == null || TextUtils.isEmpty(patternRefValue.getDefaultPattern())) {
                return "";
            }
            return patternRefValue.getDefaultPattern();
        }
        if (type != PieceType.IMAGE.getPieceType()) {
            return null;
        }
        if (!LJ(iTextPiece.getImageValue())) {
            return "";
        }
        return " ";
    }

    public static Spannable LJII(IText iText, String str, boolean z) {
        C1587540rIz c1587540rIzLIZJ;
        if (iText == null) {
            if (TextUtils.isEmpty(str)) {
                return LIZ;
            }
            return new SpannableString(str);
        }
        if (z) {
            c1587540rIzLIZJ = LIZIZ;
        } else {
            c1587540rIzLIZJ = LIZJ();
        }
        String defaultPattern = "";
        if (TextUtils.isEmpty("")) {
            defaultPattern = iText.getDefaultPattern();
        }
        Spannable spannable = LJI(defaultPattern, iText, c1587540rIzLIZJ).LIZ;
        Spannable spannable2 = LIZ;
        if (spannable != spannable2) {
            return spannable;
        }
        if (!TextUtils.isEmpty(str)) {
            return new SpannableString(str);
        }
        return spannable2;
    }

    public static C1588290rKC LJI(String str, IText iText, C1587540rIz c1587540rIz) {
        C1588290rKC c1588290rKC = new C1588290rKC();
        c1588290rKC.LIZ = LIZ;
        if (!TextUtils.isEmpty(str) && iText != null) {
            if (iText.getPieces() != null && iText.getPieces().size() != 0) {
                try {
                    ArrayList arrayList = new ArrayList();
                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                    LJIIIZ(str, iText.getPieces(), arrayList, linkedHashMap, c1587540rIz);
                    if (arrayList.size() > 0 && arrayList.size() == linkedHashMap.size()) {
                        return LIZ(arrayList, linkedHashMap, iText.getDefaultFormat(), c1587540rIz);
                    }
                    return c1588290rKC;
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.a.li.int.se.tex9.com10.tex21", "papat1andgres", "java/lang/Exception", ProfileManager.VERSION);
                    if (C936980aNh.LIZJ() != null) {
                        C936980aNh.LIZJ().LIZ(e.getStackTrace());
                    }
                    StringWriter stringWriter = new StringWriter();
                    e.printStackTrace(new PrintWriter(stringWriter));
                    HashMap map = new HashMap();
                    map.put("stack_trace", stringWriter.toString());
                    C936910aNa.LJII(C1461700o21.LIZIZ("ttlive_parse_text_status"), 1, map);
                    return c1588290rKC;
                }
            }
            SpannableString spannableString = new SpannableString(str);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_SetSpanLancet_setSpan(spannableString, new ForegroundColorSpan(LIZIZ(PieceType.STRING.getPieceType(), null, iText.getDefaultFormat(), c1587540rIz)), 0, spannableString.length(), 18);
            c1588290rKC.LIZ = spannableString;
        }
        return c1588290rKC;
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x0044  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static int LIZIZ(int r12, com.bytedance.android.live.base.model.message.ITextFormat r13, com.bytedance.android.live.base.model.message.ITextFormat r14, X.C1587540rIz r15) {
        /*
            if (r15 != 0) goto L7
            X.0rIz r15 = new X.0rIz
            r15.<init>()
        L7:
            r6 = 0
            r11 = 1
            if (r13 == 0) goto L39
            boolean r0 = r13.isUseRemoteColor()
            if (r0 == 0) goto L39
            r10 = 1
        L12:
            com.bytedance.android.live.base.model.message.PieceType r7 = com.bytedance.android.live.base.model.message.PieceType.STRING
            int r0 = r7.getPieceType()
            if (r12 != r0) goto L37
            if (r13 == 0) goto L37
            boolean r0 = r13.isUseHeighLight()
            if (r0 == 0) goto L37
        L22:
            java.lang.String r5 = "1"
            java.lang.String r4 = "java/lang/Exception"
            java.lang.String r3 = "pacol"
            java.lang.String r2 = "c.b.a.li.int.se.tex9.com10.tex21"
            if (r13 == 0) goto L44
            java.lang.String r1 = r13.getColor()
            boolean r0 = android.text.TextUtils.isEmpty(r1)
            if (r0 != 0) goto L44
            goto L3b
        L37:
            r11 = 0
            goto L22
        L39:
            r10 = 0
            goto L12
        L3b:
            int r9 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(r1)     // Catch: java.lang.Exception -> L40
            goto L45
        L40:
            r0 = move-exception
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r0, r2, r3, r4, r5)
        L44:
            r9 = 0
        L45:
            int r1 = r15.LJ
            int r0 = r7.getPieceType()
            if (r12 != r0) goto L5c
            int r8 = r15.LIZLLL
        L4f:
            if (r14 == 0) goto L89
            java.lang.String r7 = r14.getColor()
            boolean r0 = android.text.TextUtils.isEmpty(r7)
            if (r0 != 0) goto L89
            goto L80
        L5c:
            com.bytedance.android.live.base.model.message.PieceType r0 = com.bytedance.android.live.base.model.message.PieceType.USER
            int r0 = r0.getPieceType()
            if (r12 != r0) goto L67
            int r8 = r15.LIZ
            goto L4f
        L67:
            com.bytedance.android.live.base.model.message.PieceType r0 = com.bytedance.android.live.base.model.message.PieceType.GIFT
            int r0 = r0.getPieceType()
            if (r12 != r0) goto L72
            int r8 = r15.LIZIZ
            goto L4f
        L72:
            com.bytedance.android.live.base.model.message.PieceType r0 = com.bytedance.android.live.base.model.message.PieceType.PATTERN_REF
            int r0 = r0.getPieceType()
            if (r12 != r0) goto L7d
            int r8 = r15.LIZJ
            goto L4f
        L7d:
            int r8 = r15.LIZLLL
            goto L4f
        L80:
            int r6 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(r7)     // Catch: java.lang.Exception -> L85
            goto L89
        L85:
            r0 = move-exception
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r0, r2, r3, r4, r5)
        L89:
            if (r10 == 0) goto L8e
            if (r9 == 0) goto L8e
            return r9
        L8e:
            if (r11 == 0) goto L93
            if (r1 == 0) goto L93
            return r1
        L93:
            if (r8 == 0) goto L9e
            if (r14 == 0) goto L9e
            boolean r0 = r14.isUseRemoteColor()
            if (r0 != 0) goto L9e
            return r8
        L9e:
            if (r6 == 0) goto La1
            return r6
        La1:
            r0 = -1
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1596160rWt.LIZIZ(int, com.bytedance.android.live.base.model.message.ITextFormat, com.bytedance.android.live.base.model.message.ITextFormat, X.0rIz):int");
    }

    public static C1588290rKC LIZ(List<String> list, Map<Integer, ITextPiece> map, ITextFormat iTextFormat, C1587540rIz c1587540rIz) {
        int length;
        int fontSize;
        int iLIZJ;
        int width;
        C1588290rKC c1588290rKC = new C1588290rKC();
        c1588290rKC.LIZ = LIZ;
        if (!CollectionUtils.isEmpty(list) && !map.isEmpty()) {
            ArrayList arrayList = (ArrayList) list;
            if (arrayList.size() != map.size()) {
                if (C936980aNh.LIZJ() != null) {
                    C936980aNh.LIZJ().e("I18N_MESSAGE", "parse error! mTarget.size() != mTextPieceMap.size()");
                }
                return c1588290rKC;
            }
            StringBuilder sb = new StringBuilder();
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                sb.append((String) it.next());
            }
            SpannableString spannableString = new SpannableString(sb.toString());
            spannableString.setSpan(new ForegroundColorSpan(LIZIZ(PieceType.STRING.getPieceType(), null, iTextFormat, c1587540rIz)), 0, spannableString.length(), 18);
            int i = 0;
            for (int i2 = 0; i2 < arrayList.size(); i2++) {
                String str = (String) arrayList.get(i2);
                if (str == null) {
                    str = "";
                }
                ITextPiece iTextPiece = (ITextPiece) ((LinkedHashMap) map).get(Integer.valueOf(i2));
                if (iTextPiece != null && !iTextPiece.isNormalPiece()) {
                    int iLIZIZ = LIZIZ(iTextPiece.getType(), iTextPiece.getFormat(), iTextFormat, c1587540rIz);
                    if (iTextPiece.getType() != PieceType.STRING.getPieceType() && iTextPiece.getType() != PieceType.PATTERN_REF.getPieceType()) {
                        if (iTextPiece.getType() == PieceType.USER.getPieceType() && iTextPiece.getUserValue() != null) {
                            iTextPiece.getUserValue();
                            spannableString.setSpan(new ForegroundColorSpan(iLIZIZ), i, str.length() + i, 17);
                        } else if (iTextPiece.getType() == PieceType.GIFT.getPieceType() && iTextPiece.getGiftValue() != null) {
                            final IImageModel giftImage = ((IGiftImageGetter) ServiceManager.getService(IGiftImageGetter.class)).getGiftImage(iTextPiece.getGiftValue().getGiftId());
                            if (giftImage != null) {
                                ((ArrayList) c1588290rKC.LIZIZ).add(new Object(giftImage) { // from class: X.0rKD
                                    public final IImageModel LIZ;

                                    {
                                        this.LIZ = giftImage;
                                    }
                                });
                            }
                        } else if (iTextPiece.getType() == PieceType.IMAGE.getPieceType() && iTextPiece.getImageValue() != null && iTextPiece.getImageValue().getImageModel() != null && !Lists.isEmpty(iTextPiece.getImageValue().getImageModel().getUrls())) {
                            ITextPieceImage imageValue = iTextPiece.getImageValue();
                            int i3 = i + 1;
                            if (LJ(imageValue)) {
                                Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile(((InterfaceC1604770rkm) ServiceManager.getService(InterfaceC1604770rkm.class)).LJJL(imageValue.getImageModel()));
                                IImageModel imageModel = imageValue.getImageModel();
                                if (bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile != null && !bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile.isRecycled() && spannableString.length() != 0 && i >= 0 && i <= spannableString.length() && i <= i3 && imageModel != null) {
                                    Context contextLJI = C1621630sBy.LJI();
                                    if (imageModel.getWidth() != 0 && imageModel.getHeight() != 0) {
                                        width = C1621630sBy.LIZJ(imageModel.getWidth());
                                        iLIZJ = C1621630sBy.LIZJ(imageModel.getHeight());
                                    } else {
                                        iLIZJ = C1621630sBy.LIZJ(20.0f);
                                        if (bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile.getHeight() > iLIZJ) {
                                            width = (int) ((iLIZJ / bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile.getHeight()) * bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile.getWidth());
                                        } else {
                                            iLIZJ = bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile.getHeight();
                                            width = bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile.getWidth();
                                        }
                                    }
                                    BitmapDrawable bitmapDrawable = new BitmapDrawable(contextLJI.getResources(), bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile);
                                    bitmapDrawable.setBounds(0, 0, width, iLIZJ);
                                    spannableString.setSpan(new C1597000rYF(bitmapDrawable), i, i3, 33);
                                }
                            }
                        }
                    } else {
                        spannableString.setSpan(new ForegroundColorSpan(iLIZIZ), i, str.length() + i, 17);
                    }
                    if (iTextPiece.getFormat() != null) {
                        int weight = iTextPiece.getFormat().getWeight();
                        if (weight >= 700) {
                            spannableString.setSpan(new StyleSpan(1), i, str.length() + i, 33);
                        } else if (weight > 0) {
                            spannableString.setSpan(new StyleSpan(0), i, str.length() + i, 33);
                        }
                    }
                    if (iTextPiece.getFormat() != null && (fontSize = iTextPiece.getFormat().getFontSize()) > 0) {
                        spannableString.setSpan(new AbsoluteSizeSpan(fontSize, true), i, str.length() + i, 33);
                    }
                    length = str.length();
                } else {
                    length = str.length();
                }
                i += length;
            }
            c1588290rKC.LIZ = spannableString;
        }
        return c1588290rKC;
    }

    public static void LJIIIZ(String str, List<? extends ITextPiece> list, List<String> list2, Map<Integer, ITextPiece> map, C1587540rIz c1587540rIz) {
        String string;
        if (str != null && list != null && list.size() != 0) {
            ArrayList arrayList = new ArrayList();
            arrayList.add(list2);
            arrayList.add(map);
            StringBuilder sb = new StringBuilder();
            int i = 0;
            int i2 = -1;
            int i3 = -1;
            int iIntValue = -1;
            int i4 = 0;
            int i5 = 0;
            while (i4 < str.length()) {
                char cCharAt = str.charAt(i4);
                if (cCharAt != ':') {
                    if (cCharAt != '{') {
                        if (cCharAt != '}') {
                            if (cCharAt != '}') {
                            }
                        } else {
                            if (i3 != -1) {
                                string = str.subSequence(i3, i4).toString();
                            } else {
                                iIntValue = Integer.valueOf(str.subSequence(i2, i4).toString()).intValue();
                                string = "string";
                            }
                            if (iIntValue != -1) {
                                if (sb.length() > 0) {
                                    sb.delete(i, sb.length());
                                }
                                if (iIntValue >= 0 && iIntValue < list.size() && !TextUtils.isEmpty(string) && list.size() != 0) {
                                    ITextPiece iTextPiece = list.get(iIntValue);
                                    int type = iTextPiece.getType();
                                    PieceType pieceType = PieceType.HEART;
                                    if (type != pieceType.getPieceType()) {
                                        pieceType = PieceType.USER;
                                        if (type != pieceType.getPieceType()) {
                                            pieceType = PieceType.STRING;
                                            if (type != pieceType.getPieceType()) {
                                                pieceType = PieceType.GIFT;
                                                if (type != pieceType.getPieceType()) {
                                                    pieceType = PieceType.PATTERN_REF;
                                                    if (type != pieceType.getPieceType()) {
                                                        pieceType = PieceType.IMAGE;
                                                        if (type != pieceType.getPieceType()) {
                                                            pieceType = PieceType.UNKNOWN;
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    }
                                    if (pieceType.getTag().equals(string)) {
                                        ArrayList arrayList2 = (ArrayList) list2;
                                        arrayList2.add(LJIIJ(iTextPiece, c1587540rIz));
                                        map.put(Integer.valueOf(arrayList2.size() - 1), iTextPiece);
                                    }
                                }
                                i5--;
                                i3 = -1;
                                iIntValue = -1;
                            } else {
                                return;
                            }
                        }
                    } else {
                        i5++;
                        if (i5 != 1) {
                            return;
                        }
                        i2 = i4 + 1;
                        if (sb.length() > 0 && sb.length() > 0) {
                            ((ArrayList) list2).add(sb.toString());
                            ITextPiece iTextPiece2 = (ITextPiece) C21248617yr.LIZLLL(ITextPiece.class);
                            iTextPiece2.setNormalPiece(true);
                            map.put(Integer.valueOf(r11.size() - 1), iTextPiece2);
                            sb.delete(0, sb.length());
                        }
                    }
                    sb.append(cCharAt);
                } else if (i5 == 0) {
                    continue;
                } else {
                    if (i5 != 1) {
                        return;
                    }
                    iIntValue = Integer.valueOf(str.subSequence(i2, i4).toString()).intValue();
                    i3 = i4 + 1;
                    i2 = -1;
                    sb.append(cCharAt);
                }
                i4++;
                i = 0;
            }
            if (sb.length() > 0) {
                ArrayList arrayList3 = (ArrayList) list2;
                arrayList3.add(sb.toString());
                ITextPiece iTextPiece3 = (ITextPiece) C21248617yr.LIZLLL(ITextPiece.class);
                iTextPiece3.setNormalPiece(true);
                map.put(Integer.valueOf(arrayList3.size() - 1), iTextPiece3);
                sb.delete(i, sb.length());
            }
        }
    }
}
