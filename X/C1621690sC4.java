package X;

import Y.AObjectS87S0101000_32;
import android.content.Context;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.live.base.model.message.IText;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.live.liveinteract.ResCacheOpt;
import com.bytedance.android.livesdk.message.model.BaseLiveMessage;
import com.bytedance.android.livesdk.message.model.IMemberMessage;
import com.bytedance.android.livesdkapi.depend.message.MessageType;
import com.bytedance.android.livesdkapi.message.IPublicAreaCommon;
import com.bytedance.android.livesdkapi.message.PublicAreaCommon;
import com.bytedance.android.livesdkapi.message.lazy.ITextWrapper;
import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.bytedance.common.utility.StringUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.R;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Map;

@ProtoMessage("webcast.im.MemberMessage")
/* renamed from: X.0sC4, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1621690sC4 extends BaseLiveMessage implements IMemberMessage, Comparator {

    @SerializedName("member_count")
    public int a;

    @SerializedName("user")
    public User b;

    @SerializedName("is_top_user")
    public boolean c;

    @SerializedName("action")
    public int d;

    @SerializedName("top_user_no")
    public int e;

    @SerializedName("operator")
    public User f;

    @SerializedName("is_set_to_admin")
    public boolean g;

    @SerializedName("rank_score")
    public int h;

    @SerializedName("enter_type")
    public int i;

    @SerializedName("action_description")
    public String j;

    @SerializedName("anchor_display_text")
    public ITextWrapper k;

    @SerializedName("enter_effect_config")
    public C212608181z l;

    /* renamed from: m, reason: collision with root package name */
    @SerializedName("user_id")
    public long f3507m;

    @SerializedName("pop_str")
    public String n;

    @SerializedName("background_image_v2")
    public ImageModel o;

    @SerializedName("user_enter_tip_type")
    public long p;

    @SerializedName("anchor_enter_tip_type")
    public long q;

    @SerializedName("buried_point")
    public Map<String, String> r;

    @SerializedName("public_area_common")
    public PublicAreaCommon s;

    /* renamed from: t, reason: collision with root package name */
    @SerializedName("alternative_effect_config")
    public Map<String, C212608181z> f3508t;

    @Override // com.bytedance.android.livesdk.message.model.IMemberMessage
    public final long getAction() {
        return this.d;
    }

    @Override // com.bytedance.android.livesdk.message.model.IMemberMessage
    public final long getTopUserNo() {
        return this.e;
    }

    @Override // com.bytedance.android.livesdk.message.model.IMemberMessage
    public final long getAnchorEnterTipType() {
        return this.q;
    }

    @Override // com.bytedance.android.livesdk.message.model.IMemberMessage
    public final IImageModel getBackground() {
        return this.o;
    }

    @Override // com.bytedance.android.livesdk.message.model.IMemberMessage
    public final int getEnterType() {
        return this.i;
    }

    @Override // com.bytedance.android.livesdk.message.model.IMemberMessage
    public final IBaseUser getOperator() {
        return this.f;
    }

    @Override // com.bytedance.android.livesdk.message.model.IMemberMessage
    public final IBaseUser getUser() {
        return this.b;
    }

    @Override // com.bytedance.android.livesdk.message.model.IMemberMessage
    public final long getUserEnterTipType() {
        return this.p;
    }

    @Override // com.bytedance.android.live.base.model.message.IPublicScreenMessage
    public final IBaseUser getUserInMessage() {
        return this.b;
    }

    public C1621690sC4() {
        this.type = MessageType.MEMBER;
    }

    @Override // com.bytedance.android.livesdk.message.model.IMemberMessage
    public final User getUser() {
        return this.b;
    }

    @Override // com.bytedance.android.livesdk.message.model.IMemberMessage
    public final IText getMemberText() {
        return getBaseMessage().getDisplayText();
    }

    @Override // com.bytedance.android.live.base.model.message.IPublicScreenMessage
    public final IPublicAreaCommon getOrInitPublicAreaCommon() {
        if (this.s == null) {
            this.s = new PublicAreaCommon();
        }
        return this.s;
    }

    public final String LJIILJJIL() {
        if (this.j == null) {
            if (this.d != 1) {
                this.j = "";
            } else {
                this.j = LJIILLIIL(R.string.__res_0x7f11a522, new Object[0]);
            }
        }
        return this.j;
    }

    @Override // X.AbstractC1602990rhu, com.bytedance.android.live.base.model.message.IBaseLiveMessage
    public final boolean canText() {
        if (this.b != null && !StringUtils.isEmpty(getActionContent())) {
            return true;
        }
        return false;
    }

    @Override // com.bytedance.android.livesdk.message.model.IMemberMessage
    public final Map<String, String> getBuriedPoint() {
        Map<String, String> map;
        HashMap map2 = new HashMap();
        Map<String, String> map3 = this.r;
        if (map3 != null) {
            map2.putAll(map3);
        }
        PublicAreaCommon publicAreaCommon = this.s;
        if (publicAreaCommon != null && (map = publicAreaCommon.trackingParams) != null) {
            map2.putAll(map);
        }
        return map2;
    }

    public final int hashCode() {
        return C1621710sC6.LIZ(17, Long.valueOf(getBaseMessage().getMessageId()));
    }

    @Override // com.bytedance.android.livesdk.message.model.BaseLiveMessage, X.AbstractC1602990rhu, com.bytedance.android.live.base.model.message.IBaseLiveMessage
    public final boolean supportDisplayText() {
        if (getBaseMessage() != null && getBaseMessage().supportDisplayText() && !this.c) {
            return true;
        }
        return false;
    }

    @Override // com.bytedance.android.livesdk.message.model.IMemberMessage
    public final IMemberMessage.IEffectConfigBean getEffectConfig() {
        String str;
        C212608181z c212608181z = this.l;
        if (c212608181z != null && (str = c212608181z.LJIJJ) != null && str.equals("ecom_fansclub") && ((InterfaceC1931707ai) C1486650ogG.LIZJ(InterfaceC1931707ai.class)).enableEcomFansClubReverse()) {
            Map<String, C212608181z> map = this.f3508t;
            if (map != null) {
                return map.get("ecom_fansclub_reverse");
            }
            return null;
        }
        return this.l;
    }

    @Override // com.bytedance.android.livesdk.message.model.IMemberMessage
    public final String getTopDescription() {
        int i = this.i;
        if (i != 15) {
            if (i != 1000) {
                if (i != 2000) {
                    if (i != 3000) {
                        if (i != 4000) {
                            return "";
                        }
                        return LJIILLIIL(R.string.__res_0x7f11a0b2, new Object[0]);
                    }
                    return LJIILLIIL(R.string.__res_0x7f11a0b4, new Object[0]);
                }
                return LJIILLIIL(R.string.__res_0x7f11a0b3, new Object[0]);
            }
            return LJIILLIIL(R.string.__res_0x7f11a0b1, new Object[0]);
        }
        return LJIILLIIL(R.string.__res_0x7f11a554, new Object[0]);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("MemberMessage{action=");
        sb.append(this.d);
        sb.append(", enterType=");
        sb.append(this.i);
        sb.append(", actionDescription='");
        sb.append(this.j);
        sb.append('\'');
        sb.append(", enterEffectConfig=");
        sb.append(this.l);
        sb.append(", userId=");
        sb.append(this.f3507m);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    @Override // com.bytedance.android.livesdk.message.model.IMemberMessage
    public final String getActionContent() {
        String strLIZIZ;
        String strLIZIZ2;
        User user = this.f;
        if (user != null) {
            C1587960rJf.LIZIZ(user);
        }
        String strLIZIZ3 = "";
        switch (this.d) {
            case 1:
                if (this.c) {
                    return LJIILLIIL(R.string.__res_0x7f11a50a, Integer.valueOf(this.e), LJIILJJIL());
                }
                return LJIILJJIL();
            case 2:
                if (this.c) {
                    return LJIILLIIL(R.string.__res_0x7f11a50b, Integer.valueOf(this.e));
                }
                return LJIILLIIL(R.string.__res_0x7f11a528, new Object[0]);
            case 3:
                if (this.b == null) {
                    return "";
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append(C1587960rJf.LIZIZ(this.b));
                sb.append(LJIILLIIL(R.string.__res_0x7f11a531, new Object[0]));
                return StringBuilderCache.release(sb);
            case 4:
                if (this.b == null) {
                    return "";
                }
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append(C1587960rJf.LIZIZ(this.b));
                sb2.append(LJIILLIIL(R.string.__res_0x7f11a533, new Object[0]));
                return StringBuilderCache.release(sb2);
            case 5:
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append(C1587960rJf.LIZIZ(this.b));
                sb3.append(" ");
                sb3.append(LJIILLIIL(R.string.__res_0x7f11a52e, new Object[0]));
                return StringBuilderCache.release(sb3);
            case 6:
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append(C1587960rJf.LIZIZ(this.b));
                sb4.append(" ");
                sb4.append(LJIILLIIL(R.string.__res_0x7f11a51c, new Object[0]));
                return StringBuilderCache.release(sb4);
            case 8:
                if (this.e > 0) {
                    if (this.g) {
                        return LJIILLIIL(R.string.__res_0x7f11a51b, C1587960rJf.LIZIZ(this.b), Integer.valueOf(this.e));
                    }
                    return LJIILLIIL(R.string.__res_0x7f11a51a, C1587960rJf.LIZIZ(this.b), Integer.valueOf(this.e));
                }
            case 7:
            default:
                return "";
            case 9:
                Object[] objArr = new Object[2];
                User user2 = this.b;
                if (user2 == null) {
                    strLIZIZ2 = "";
                } else {
                    strLIZIZ2 = C1587960rJf.LIZIZ(user2);
                }
                objArr[0] = strLIZIZ2;
                User user3 = this.f;
                if (user3 != null) {
                    strLIZIZ3 = C1587960rJf.LIZIZ(user3);
                }
                objArr[1] = strLIZIZ3;
                return LJIILLIIL(R.string.__res_0x7f11a532, objArr);
            case 10:
                Object[] objArr2 = new Object[2];
                User user4 = this.b;
                if (user4 == null) {
                    strLIZIZ = "";
                } else {
                    strLIZIZ = C1587960rJf.LIZIZ(user4);
                }
                objArr2[0] = strLIZIZ;
                User user5 = this.f;
                if (user5 != null) {
                    strLIZIZ3 = C1587960rJf.LIZIZ(user5);
                }
                objArr2[1] = strLIZIZ3;
                return LJIILLIIL(R.string.__res_0x7f11a534, objArr2);
            case 11:
                if (this.b == null) {
                    return "";
                }
                StringBuilder sb5 = StringBuilderCache.get();
                sb5.append(C1587960rJf.LIZIZ(this.b));
                sb5.append(LJIILLIIL(R.string.__res_0x7f11a525, new Object[0]));
                return StringBuilderCache.release(sb5);
        }
    }

    @Override // java.util.Comparator
    public final boolean equals(Object obj) {
        if (!(obj instanceof C1621690sC4) || getBaseMessage().getMessageId() != ((AbstractC1602990rhu) obj).getBaseMessage().getMessageId()) {
            return false;
        }
        return true;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        int i = ((C1621690sC4) obj).h;
        int i2 = ((C1621690sC4) obj2).h;
        if (i == i2) {
            return -1;
        }
        return i - i2;
    }

    public static String LJIILLIIL(int i, Object... objArr) {
        Object objInvoke;
        Context contextLJI = C1621630sBy.LJI();
        if (objArr.length > 0) {
            return contextLJI.getResources().getString(i, objArr);
        }
        AObjectS87S0101000_32 aObjectS87S0101000_32 = new AObjectS87S0101000_32(contextLJI, i, 0);
        ResCacheOpt resCacheOpt = ResCacheOpt.LIZ;
        ResCacheOpt resCacheOpt2 = ResCacheOpt.LIZ;
        Integer numValueOf = Integer.valueOf(i);
        Map<Integer, String> map = ResCacheOpt.LJ;
        resCacheOpt2.getClass();
        if (!ResCacheOpt.LIZJ) {
            objInvoke = aObjectS87S0101000_32.invoke();
        } else {
            HashMap map2 = (HashMap) map;
            objInvoke = map2.get(numValueOf);
            if (objInvoke == null) {
                objInvoke = aObjectS87S0101000_32.invoke();
                map2.put(numValueOf, objInvoke);
            }
        }
        return (String) objInvoke;
    }
}
