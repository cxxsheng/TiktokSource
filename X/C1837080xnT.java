package X;

import android.text.TextUtils;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.service.model.ChatRoomEnterType;
import com.ss.android.ugc.aweme.im.service.model.EnterChatParamsV2;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import java.util.HashMap;
import java.util.Map;

/* renamed from: X.0xnT, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1837080xnT extends C1837110xnW {
    public static final /* synthetic */ int W = 0;
    public String U;
    public String V;

    @Override // X.C1837110xnW
    public final int vl1() {
        return 33;
    }

    @Override // X.C1837110xnW, X.AbstractC1837100xnV
    public final HashMap<String, String> Zk1() {
        return wl1();
    }

    @Override // X.C1837110xnW
    public final Map<String, String> sl1() {
        return wl1();
    }

    @Override // X.C1837110xnW, X.AbstractC1837100xnV
    public final String LLLZZIL() {
        String str = this.d;
        if (str == null) {
            return super.LLLZZIL();
        }
        return str;
    }

    @Override // X.C1837110xnW
    public final Map tl1() {
        HashMap<String, String> mapWl1 = wl1();
        String str = this.d;
        if (str != null && !TextUtils.isEmpty(str)) {
            mapWl1.put("enter_from", str);
        }
        return mapWl1;
    }

    @Override // X.C1837110xnW
    public final HashMap<String, String> ul1() {
        HashMap<String, String> mapWl1 = wl1();
        String str = this.d;
        if (str != null && !TextUtils.isEmpty(str)) {
            mapWl1.put("enter_from", str);
        }
        return mapWl1;
    }

    public final HashMap<String, String> wl1() {
        HashMap<String, String> map = new HashMap<>();
        String str = this.U;
        if (str != null && !TextUtils.isEmpty(str)) {
            map.put("client_key", str);
        }
        String str2 = this.V;
        if (str2 != null && !TextUtils.isEmpty(str2)) {
            map.put("open_id", str2);
        }
        return map;
    }

    @Override // X.C1837110xnW, X.AbstractC1837100xnV
    public final EnterChatParamsV2 bl1() {
        String str;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("the shouldUseFloatMode ");
        sb.append(this.K);
        IMLog.i(StringBuilderCache.release(sb));
        HashMap<String, String> mapWl1 = wl1();
        mapWl1.put("enter_chat_create_group_type", "238");
        C0LKR c0lkr = new C0LKR(ChatRoomEnterType.TypeGroup.getIntValue());
        c0lkr.LIZLLL = this.a;
        String str2 = this.d;
        if (str2 != null && str2.length() != 0) {
            str = this.d;
        } else {
            str = "video_comment_link";
        }
        c0lkr.LJI = str;
        String str3 = this.S;
        if (str3.length() == 0) {
            str3 = "comment_link";
        }
        c0lkr.LJII = str3;
        EnterChatParamsV2.BusinessExtra businessExtra = new EnterChatParamsV2.BusinessExtra(false, -1, 1.0f, false, 0L, false, -1, null, -1, false, 0, null, 0, -1, false, true, null, null, "", null, null, null, null, null, "", null, 0, null, "", null, null, null, null, 0L, "", null, null, null, null, null, null, null, null, null, null, null, Boolean.FALSE, null, false, null, false, false, 0, null, null, null, null, 0, false, -1.0f, false, "", "", null, "", null, false, null, null, null, false, null, null, false, null);
        businessExtra.setEnterFromEnum(8);
        businessExtra.setNeedHalfScreen(this.K);
        c0lkr.LJIIIIZZ = businessExtra;
        c0lkr.LIZIZ(mapWl1);
        return c0lkr.LIZ();
    }

    @Override // X.C1837110xnW, X.AbstractC1837100xnV
    public final void hl1(C1837050xnQ c1837050xnQ, FragmentActivity fragmentActivity) {
        String str;
        String str2;
        String str3;
        String str4;
        String str5;
        String str6;
        String str7;
        String str8;
        String str9;
        super.hl1(c1837050xnQ, fragmentActivity);
        String str10 = null;
        if (c1837050xnQ != null) {
            str = c1837050xnQ.LJJIIJ;
        } else {
            str = null;
        }
        this.U = str;
        if (c1837050xnQ != null) {
            str2 = c1837050xnQ.LJJIIJZLJL;
        } else {
            str2 = null;
        }
        this.V = str2;
        if (c1837050xnQ != null) {
            str3 = c1837050xnQ.LJIIZILJ;
        } else {
            str3 = null;
        }
        this.d = str3;
        if (c1837050xnQ != null) {
            str4 = c1837050xnQ.LJIJI;
        } else {
            str4 = null;
        }
        this.l = str4;
        if (c1837050xnQ != null) {
            str5 = c1837050xnQ.LJJJ;
        } else {
            str5 = null;
        }
        this.f = str5;
        if (c1837050xnQ != null) {
            str6 = c1837050xnQ.LJJIZ;
        } else {
            str6 = null;
        }
        this.g = str6;
        if (c1837050xnQ != null) {
            str7 = c1837050xnQ.LJJJI;
        } else {
            str7 = null;
        }
        this.h = str7;
        if (c1837050xnQ != null) {
            str8 = c1837050xnQ.LJJJIL;
        } else {
            str8 = null;
        }
        this.i = str8;
        if (c1837050xnQ != null) {
            str9 = c1837050xnQ.LJJJJ;
        } else {
            str9 = null;
        }
        this.j = str9;
        if (c1837050xnQ != null) {
            str10 = c1837050xnQ.LJJJJI;
        }
        this.k = str10;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("the clientKey ");
        sb.append(this.U);
        sb.append(" openId ");
        sb.append(this.V);
        sb.append(" enterFrom ");
        sb.append(this.d);
        sb.append(' ');
        IMLog.i(StringBuilderCache.release(sb));
    }
}
