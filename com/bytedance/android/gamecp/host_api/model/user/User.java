package com.bytedance.android.gamecp.host_api.model.user;

import X.C21247217yd;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C2549509sA;
import X.C260390A2g;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import X.InterfaceC2508409lX;
import Y.AObjectS332S0100000_43;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.android.gamecp.host_api.GameCpTargetUtils;
import com.bytedance.android.gamecp.host_api.HostProxy;
import com.bytedance.android.gamecp.host_api.model.ImageModel;
import com.bytedance.android.gamecp.host_api.service.IHostUserService;
import com.bytedance.android.gamecp.host_api.util.gson.GsonHelper;
import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import kotlin.jvm.internal.AFLambdaS301S0000000_5;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@ProtoMessage("webcast.data.GameUser")
/* loaded from: classes51.dex */
public class User implements IUser, InterfaceC2508409lX {
    public static final C2549509sA Companion = new Object() { // from class: X.09sA
    };
    public static final InterfaceC21248117ym<User> META;
    public static final InterfaceC21252217zR meta_avatar_thumb;
    public static final InterfaceC21252217zR meta_nickname;
    public static final InterfaceC21252217zR meta_open_id;
    public static final InterfaceC21252217zR meta_sec_user_id;
    public static final InterfaceC21252217zR meta_user_id;

    @SerializedName("avatar_thumb")
    public ImageModel _mAvatarThumb;

    @SerializedName("user_id")
    public String _mId;

    @SerializedName("nickname")
    public String _mNickname;

    @SerializedName("sec_user_id")
    public String _mSecUid;

    @SerializedName("open_id")
    public String _openId;
    public transient FlexDataNode dataNode;
    public String mAvatarLargeStr;
    public String mAvatarMediumStr;
    public String mAvatarThumbStr;
    public boolean mShouldUseRealName;

    public static /* synthetic */ void getDataNode$annotations() {
    }

    private final ImageModel getMAvatarThumb() {
        return this._mAvatarThumb;
    }

    private final String getMId() {
        return this._mId;
    }

    private final String getMNickname() {
        return this._mNickname;
    }

    private final String getMSecUid() {
        return this._mSecUid;
    }

    private final String getOpenId() {
        return this._openId;
    }

    private final void setMAvatarThumb(ImageModel imageModel) {
        this._mAvatarThumb = imageModel;
    }

    private final void setMId(String str) {
        this._mId = str;
    }

    private final void setMNickname(String str) {
        this._mNickname = str;
    }

    private final void setMSecUid(String str) {
        this._mSecUid = str;
    }

    private final void setOpenId(String str) {
        this._openId = str;
    }

    @Override // X.InterfaceC2508409lX
    public final FlexDataNode getDataNode() {
        return this.dataNode;
    }

    public final ImageModel get_mAvatarThumb() {
        return this._mAvatarThumb;
    }

    public final String get_mId() {
        return this._mId;
    }

    public final String get_mNickname() {
        return this._mNickname;
    }

    public final String get_mSecUid() {
        return this._mSecUid;
    }

    public final String get_openId() {
        return this._openId;
    }

    public final void set_mAvatarThumb(ImageModel imageModel) {
        this._mAvatarThumb = imageModel;
    }

    public final void set_mId(String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        this._mId = value;
    }

    public final void set_mNickname(String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        this._mNickname = value;
    }

    public final void set_mSecUid(String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        this._mSecUid = value;
    }

    public final void set_openId(String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        this._openId = value;
    }

    public final boolean isShouldUseRealName() {
        return this.mShouldUseRealName;
    }

    @Override // com.bytedance.android.gamecp.host_api.model.user.IUser
    public String getRealNickName() {
        return getMNickname();
    }

    @Override // com.bytedance.android.gamecp.host_api.model.user.IUser
    public String getSecUid() {
        return getMSecUid();
    }

    @Override // com.bytedance.android.gamecp.host_api.model.user.IUser
    public String getId() {
        if (GameCpTargetUtils.isSaaS()) {
            return getOpenId();
        }
        return getMId();
    }

    public final String getIdStr() {
        if (GameCpTargetUtils.isSaaS()) {
            return getOpenId();
        }
        return getMId();
    }

    public User() {
        this.dataNode = new ReflectiveFlexDataNode(this);
        this._mNickname = "";
        this._mId = "0";
        this._openId = "0";
        this._mSecUid = "";
    }

    @Override // 
    public ImageModel getAvatarLarge() {
        try {
            if (getMAvatarThumb() == null && !TextUtils.isEmpty(this.mAvatarThumbStr)) {
                setMAvatarThumb((ImageModel) GsonHelper.get().fromJson(this.mAvatarThumbStr, ImageModel.class));
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.g.hos11.mo.us.User", "getAvatarLarge", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        return getMAvatarThumb();
    }

    @Override // 
    public ImageModel getAvatarMedium() {
        try {
            if (getMAvatarThumb() == null && !TextUtils.isEmpty(this.mAvatarThumbStr)) {
                setMAvatarThumb((ImageModel) GsonHelper.get().fromJson(this.mAvatarThumbStr, ImageModel.class));
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.g.hos11.mo.us.User", "getAvatarMedium", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        return getMAvatarThumb();
    }

    @Override // 
    public ImageModel getAvatarThumb() {
        try {
            if (getMAvatarThumb() == null && !TextUtils.isEmpty(this.mAvatarThumbStr)) {
                setMAvatarThumb((ImageModel) GsonHelper.get().fromJson(this.mAvatarThumbStr, ImageModel.class));
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.g.hos11.mo.us.User", "gavthu", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        return getMAvatarThumb();
    }

    @Override // com.bytedance.android.gamecp.host_api.model.user.IUser
    public String getNickName() {
        if (this.mShouldUseRealName) {
            return getMNickname();
        }
        IHostUserService userService = HostProxy.getHostService().getUserService();
        if (userService.userNameIsProtected()) {
            String protectedName = userService.getProtectedName(getMNickname(), getMId());
            if (protectedName == null) {
                return "";
            }
            return protectedName;
        }
        return getMNickname();
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [X.09sA] */
    static {
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("nickname", 3, c260390A2g, null);
        meta_nickname = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("user_id", 1, c260390A2g, null);
        meta_user_id = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("open_id", 2, c260390A2g, null);
        meta_open_id = c21247917yk3;
        C21247917yk c21247917yk4 = new C21247917yk("avatar_thumb", 4, new C21247617yh("webcast.data.GameImage"), AFLambdaS301S0000000_5.get$arr$(130));
        meta_avatar_thumb = c21247917yk4;
        C21247917yk c21247917yk5 = new C21247917yk("sec_user_id", 5, c260390A2g, null);
        meta_sec_user_id = c21247917yk5;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk2, c21247917yk3, c21247917yk5, c21247917yk, c21247917yk4};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(User.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.data.GameUser");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 5);
        META = new C21247717yi(User.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
    }

    public final void setAVatarMediumStr(String str) {
        this.mAvatarMediumStr = str;
    }

    public final void setAvatarLarge(ImageModel imageModel) {
        setMAvatarThumb(imageModel);
    }

    public final void setAvatarLargeStr(String str) {
        this.mAvatarLargeStr = str;
    }

    public final void setAvatarMedium(ImageModel imageModel) {
        setMAvatarThumb(imageModel);
    }

    public final void setAvatarThumb(ImageModel imageModel) {
        setMAvatarThumb(imageModel);
    }

    public final void setAvatarThumbStr(String str) {
        this.mAvatarThumbStr = str;
    }

    public final void setShouldUseRealName(boolean z) {
        this.mShouldUseRealName = z;
    }

    public final void setNickName(String str) {
        if (str == null) {
            str = "";
        }
        setMNickname(str);
    }

    public final void setSecUid(String secUid) {
        Intrinsics.checkNotNullParameter(secUid, "secUid");
        setMSecUid(secUid);
    }

    public final void setId(String id) {
        Intrinsics.checkNotNullParameter(id, "id");
        if (GameCpTargetUtils.isSaaS()) {
            setOpenId(id);
        } else {
            setMId(id);
        }
    }

    public final void setIdStr(String str) {
        if (GameCpTargetUtils.isSaaS()) {
            if (str == null) {
                str = "";
            }
            setOpenId(str);
        } else {
            if (str == null) {
                str = "";
            }
            setMId(str);
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public User(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        this.dataNode = new ReflectiveFlexDataNode(this);
        this._mNickname = "";
        this._mId = "0";
        this._openId = "0";
        this._mSecUid = "";
        getDataNode().initWith(reader, META);
    }
}
