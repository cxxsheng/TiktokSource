package X;

import O.O;
import Y.AComparatorS67S0000000_13;
import android.app.Activity;
import android.content.Context;
import android.graphics.Paint;
import android.net.Uri;
import android.text.SpannableString;
import android.text.TextPaint;
import android.text.TextUtils;
import android.text.style.ClickableSpan;
import android.text.style.LineHeightSpan;
import android.util.Pair;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.Message;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.commerce.OfflineInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.model.EPlatformCardContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.MicroAppInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.model.TextContent;
import com.ss.android.ugc.aweme.im.sdk.setting.ImForceSecLinkForEnterpriseSetting;
import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.TreeMap;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0MZb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C574680MZb {
    public static String LIZIZ(String str, String str2, List list, Map map) {
        TreeMap treeMap = new TreeMap(new AComparatorS67S0000000_13(11));
        for (String str3 : map.keySet()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("{{");
            sb.append(str3);
            sb.append("}}");
            treeMap.put(Integer.valueOf(str.indexOf(StringBuilderCache.release(sb))), str3);
        }
        for (String str4 : treeMap.values()) {
            EPlatformCardContent.LinkItem linkItem = (EPlatformCardContent.LinkItem) map.get(str4);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("{{");
            sb2.append(str4);
            sb2.append("}}");
            String strRelease = StringBuilderCache.release(sb2);
            int iIndexOf = str2.indexOf(strRelease);
            if (linkItem != null) {
                if (list != null) {
                    list.add(new Pair(Integer.valueOf(iIndexOf), linkItem));
                }
                str2 = str2.replace(strRelease, linkItem.name);
            }
        }
        return str2;
    }

    public static void LIZ(final SessionInfo sessionInfo, TextView textView, String str, Map<String, EPlatformCardContent.LinkItem> map, final String str2, final long j, final int i, final int i2, final InterfaceC574540MYn interfaceC574540MYn, final Message message) {
        final boolean z;
        MicroAppInfo microAppInfo;
        if (map != null && !map.isEmpty()) {
            ((ViewGroup.MarginLayoutParams) textView.getLayoutParams()).bottomMargin = (int) UIUtils.dip2Px(textView.getContext(), 5.0f);
            ArrayList arrayList = new ArrayList();
            SpannableString spannableString = new SpannableString(LIZIZ(str, str, arrayList, map));
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                Pair pair = (Pair) it.next();
                EPlatformCardContent.ExtraParams extraParams = ((EPlatformCardContent.LinkItem) pair.second).extraParams;
                if (extraParams != null && TextUtils.equals(extraParams.showMoreButton, "0")) {
                    z = false;
                } else {
                    z = true;
                }
                EPlatformCardContent.LinkItem linkItem = (EPlatformCardContent.LinkItem) pair.second;
                if (linkItem != null && (microAppInfo = linkItem.microAppInfo) != null && !TextUtils.isEmpty(microAppInfo.getSchema())) {
                    PlatformAbility.LIZIZ.getMiniApp().preloadMiniApp(linkItem.microAppInfo.getSchema());
                }
                final Context context = textView.getContext();
                final EPlatformCardContent.LinkItem linkItem2 = (EPlatformCardContent.LinkItem) pair.second;
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_SetSpanLancet_setSpan(spannableString, new ClickableSpan(sessionInfo, context, str2, j, linkItem2, i, i2, z, interfaceC574540MYn, message) { // from class: X.0Mau
                    public final EPlatformCardContent.LinkItem a;
                    public final int b;
                    public final int c;
                    public final Context d;
                    public final String e;
                    public final long f;
                    public final boolean g;
                    public final InterfaceC574540MYn h;
                    public final Message i;
                    public final SessionInfo j;

                    public final void LIZ() throws UnsupportedEncodingException {
                        boolean z2;
                        String str3;
                        String string;
                        Uri uriBuild = Uri.parse(this.a.value);
                        String queryParameter = uriBuild.getQueryParameter("target");
                        if (queryParameter != null && queryParameter.endsWith(".pdf")) {
                            C1754270vdu.LIZ().getProxy().downloadPdf(this.d, queryParameter, "application/pdf");
                            return;
                        }
                        if (!this.g) {
                            uriBuild = uriBuild.buildUpon().appendQueryParameter("hide_more", ProfileManager.VERSION).build();
                        }
                        EPlatformCardContent.ExtraParams extraParams2 = this.a.extraParams;
                        if (extraParams2 != null && ProfileManager.VERSION.equals(extraParams2.showCustomIcon)) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        if (z2) {
                            if (ProfileManager.VERSION.equals(this.a.extraParams.needLightMode)) {
                                str3 = "&hybrid_sdk_version=bullet&nav_bar_color=ffffff&title_color=000000&status_bar_color=ffffff&status_font_dark=1&loading_bgcolor=ffffff";
                            } else {
                                str3 = "&hybrid_sdk_version=bullet";
                            }
                            if (C0LKL.LIZIZ(uriBuild.toString())) {
                                try {
                                    string = URLEncoder.encode(uriBuild.toString(), "UTF-8");
                                } catch (UnsupportedEncodingException e) {
                                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.cha.lin17", "hcllin", "java/io/UnsupportedEncodingException", ProfileManager.VERSION);
                                    C559630LqQ.LIZJ(e);
                                    string = uriBuild.toString();
                                }
                                C1726060uuP.LIZJ(O.C("aweme://webview?url=", string, str3), "pigeon_retailer", "smart_router");
                            } else {
                                C1726060uuP.LIZJ(uriBuild.toString(), "pigeon_retailer", "smart_router");
                            }
                        } else if (((Boolean) ImForceSecLinkForEnterpriseSetting.LIZ.getValue()).booleanValue()) {
                            C1726060uuP.LIZJ(uriBuild.toString(), "open_enterprise_data_detail", "smart_router");
                        } else {
                            C1754270vdu.LIZ().getProxy().openUrl(this.d, uriBuild, false);
                        }
                        C1854550yFe.LJJJJZ(this.e, String.valueOf(this.f), "text");
                    }

                    @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
                    public final void updateDrawState(TextPaint textPaint) {
                        if (this.i.isSelf()) {
                            textPaint.setUnderlineText(true);
                            textPaint.setColor(this.b);
                        } else {
                            textPaint.setUnderlineText(false);
                            textPaint.setColor(this.c);
                        }
                    }

                    @Override // android.text.style.ClickableSpan
                    public final void onClick(View view) throws JSONException, UnsupportedEncodingException {
                        ArrayList arrayList2;
                        String str3;
                        InterfaceC574540MYn interfaceC574540MYn2 = this.h;
                        if (interfaceC574540MYn2 != null) {
                            interfaceC574540MYn2.LIZ(this.a.name);
                        }
                        Message message2 = this.i;
                        if (message2 != null && message2.isSelf() && this.a.actionType != 2) {
                            return;
                        }
                        Conversation conversationLJII = C1723450uqC.LIZ().LJII(this.j.getConversationId());
                        EPlatformCardContent.LinkItem linkItem3 = this.a;
                        int i3 = linkItem3.actionType;
                        if (i3 != 1) {
                            if (i3 != 2) {
                                if (i3 != 3) {
                                    if (i3 != 4) {
                                        if (i3 == 5) {
                                            Message message3 = this.i;
                                            Set<Integer> set = C571090MLg.LIZ;
                                            C571090MLg.LJI(message3, "enterprise_click_company_message", null, null, 12);
                                            C575560Mb1.LIZ(C1740710vI2.LIZJ(), this.a.phoneNumber);
                                            return;
                                        }
                                        return;
                                    }
                                    MicroAppInfo microAppInfo2 = linkItem3.microAppInfo;
                                    if (microAppInfo2 != null && !TextUtils.isEmpty(microAppInfo2.getSchema()) && PlatformAbility.LIZIZ.getMiniApp().openMiniApp(this.d, this.a.microAppInfo.getSchema())) {
                                        return;
                                    }
                                    LIZ();
                                    return;
                                }
                                HashMap map2 = new HashMap();
                                PlatformAbility platformAbility = PlatformAbility.LIZIZ;
                                JSONObject jSONObjectLJJIII = platformAbility.getEnterprise().LJJIII();
                                platformAbility.getEnterprise().LJIJJLI();
                                map2.put("gscenario", jSONObjectLJJIII);
                                try {
                                    JSONObject jSONObjectPut = new JSONObject().put("im_message_id", String.valueOf(this.f));
                                    SessionInfo sessionInfo2 = this.j;
                                    if (sessionInfo2 != null) {
                                        if (sessionInfo2.isGroupChat()) {
                                            str3 = "2";
                                        } else {
                                            str3 = ProfileManager.VERSION;
                                        }
                                        jSONObjectPut.put("conversation_short_id", String.valueOf(conversationLJII.getConversationShortId()));
                                        jSONObjectPut.put("conversation_type", str3);
                                    }
                                    map2.put("custom_fields", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(new JSONObject(Collections.singletonMap("enterprise_tab_extra", jSONObjectPut))));
                                } catch (Exception e) {
                                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.cha.lin17", "ocl", "java/lang/Exception", ProfileManager.VERSION);
                                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                                }
                                PlatformAbility platformAbility2 = PlatformAbility.LIZIZ;
                                InterfaceC1722310uoM enterprise = platformAbility2.getEnterprise();
                                Activity activity = (Activity) this.d;
                                EPlatformCardContent.LinkItem linkItem4 = this.a;
                                if (linkItem4 == null) {
                                    arrayList2 = null;
                                } else {
                                    OfflineInfo.Phone phone = new OfflineInfo.Phone();
                                    phone.setPhone(linkItem4.phoneNumber);
                                    phone.setEncryptKey(linkItem4.phoneEncryptKey);
                                    phone.setPhoneId(linkItem4.phoneInstanceId);
                                    if (!TextUtils.isEmpty(linkItem4.phoneEncryptKey)) {
                                        platformAbility2.getEnterprise().LJIIJ(phone);
                                    }
                                    arrayList2 = new ArrayList();
                                    arrayList2.add(phone);
                                }
                                enterprise.LJIIJJI(activity, arrayList2, map2);
                                Message message4 = this.i;
                                Set<Integer> set2 = C571090MLg.LIZ;
                                C571090MLg.LJI(message4, "enterprise_click_company_message", null, null, 12);
                                C1854550yFe.LJJJJZ(this.e, String.valueOf(this.f), "phone");
                                return;
                            }
                            LIZ();
                            return;
                        }
                        TextContent textContentObtain = TextContent.obtain(linkItem3.value);
                        final C1743650vMm c1743650vMmLIZIZ = C1743660vMn.LIZIZ(null);
                        c1743650vMmLIZIZ.LJIIJ(textContentObtain);
                        c1743650vMmLIZIZ.LIZJ(this.e);
                        Message message5 = this.i;
                        if (message5 != null && message5.getExt().get("a:saiyan:open:biz_msg") != null) {
                            HashMap map3 = new HashMap();
                            map3.put("a:saiyan:open:biz_msg", this.i.getExt().get("a:saiyan:open:biz_msg"));
                            c1743650vMmLIZIZ.LIZ.LJFF = map3;
                        }
                        new C2348771Gq8(this.d, new InterfaceC2348781Gq9() { // from class: X.0Mav
                            @Override // X.InterfaceC2348781Gq9
                            public final void sendMsg() {
                                c1743650vMmLIZIZ.LJII();
                            }
                        }).sendMsg();
                        C1854550yFe.LJJJJZ(this.e, String.valueOf(this.f), "question_list");
                    }

                    {
                        this.a = linkItem2;
                        this.b = i;
                        this.c = i2;
                        this.d = context;
                        this.e = str2;
                        this.f = j;
                        this.g = z;
                        this.h = interfaceC574540MYn;
                        this.i = message;
                        this.j = sessionInfo;
                    }
                }, ((Integer) pair.first).intValue(), ((Integer) pair.first).intValue() + ((EPlatformCardContent.LinkItem) pair.second).name.length(), 33);
                final int iDip2Px = (int) UIUtils.dip2Px(textView.getContext(), 12.0f);
                final int iIntValue = ((Integer) pair.first).intValue();
                ((Integer) pair.first).intValue();
                ((EPlatformCardContent.LinkItem) pair.second).name.length();
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_SetSpanLancet_setSpan(spannableString, new LineHeightSpan(iDip2Px, iIntValue) { // from class: X.0Ma9
                    public final int a;
                    public int b;
                    public int c;
                    public final int d;

                    {
                        this.a = iDip2Px;
                        this.d = iIntValue;
                    }

                    @Override // android.text.style.LineHeightSpan
                    public final void chooseHeight(CharSequence charSequence, int i3, int i4, int i5, int i6, Paint.FontMetricsInt fontMetricsInt) {
                        if (this.b == 0 && this.c == 0) {
                            int i7 = fontMetricsInt.ascent;
                            this.b = i7;
                            this.c = i7 - this.a;
                        }
                        if (i3 == this.d) {
                            fontMetricsInt.ascent = this.c;
                        } else {
                            fontMetricsInt.ascent = this.b;
                        }
                    }
                }, ((Integer) pair.first).intValue(), ((Integer) pair.first).intValue() + ((EPlatformCardContent.LinkItem) pair.second).name.length(), 33);
            }
            C574520MYl.LIZ(textView, spannableString);
            return;
        }
        ((ViewGroup.MarginLayoutParams) textView.getLayoutParams()).bottomMargin = 0;
        C574520MYl.LIZ(textView, str);
    }
}
