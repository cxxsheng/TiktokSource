package com.bytedance.android.livesdk.interactivity.service.model;

import X.C21247217yd;
import X.C21247617yh;
import X.C21247817yj;
import X.C21247917yk;
import X.InterfaceC21248217yn;
import X.InterfaceC21252217zR;
import Y.AObjectS332S0100000_43;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.base.model.user.PublicAreaBadgeInfo;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import java.util.ArrayList;
import kotlin.jvm.internal.AFLambdaS301S0000000_5;
import kotlin.jvm.internal.Reflection;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public interface ICommunityUser extends InterfaceC21248217yn<IBaseUser>, IBaseUser {
    public static final Companion Companion = Companion.LIZ;

    @Override // com.bytedance.android.live.base.model.user.IBaseUser, com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castTo(Class cls);

    @Override // com.bytedance.android.live.base.model.user.IBaseUser, com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castToOrNull(Class cls);

    @Override // com.bytedance.android.live.base.model.user.IBaseUser
    /* synthetic */ IImageModel getAvatarThumb();

    @Override // X.InterfaceC21248217yn
    /* synthetic */ Object getFlexInstance();

    PublicAreaBadgeInfo getPublicAreaBadgeInfo();

    @Override // com.bytedance.android.live.base.model.user.IBaseUser
    /* synthetic */ String getSafeNicName();

    @Override // com.bytedance.android.live.base.model.user.IBaseUser
    /* synthetic */ String getWebcastUid();

    @Override // com.bytedance.android.live.base.model.user.IBaseUser
    /* synthetic */ void setAvatarThumb(IImageModel iImageModel);

    void setPublicAreaBadgeInfo(PublicAreaBadgeInfo publicAreaBadgeInfo);

    @Override // com.bytedance.android.live.base.model.user.IBaseUser
    /* synthetic */ void setSafeNicName(String str);

    @Override // com.bytedance.android.live.base.model.user.IBaseUser
    /* synthetic */ void setWebcastUid(String str);

    public static final class Companion {
        public static final /* synthetic */ Companion LIZ = new Companion();
        public static final C21247917yk LIZIZ;
        public static final C21247817yj LIZJ;

        static {
            C21247917yk c21247917yk = new C21247917yk("public_area_badge_info", 78, new C21247617yh("webcast.data.User.PublicAreaBadgeInfo"), AFLambdaS301S0000000_5.get$arr$(1123));
            LIZIZ = c21247917yk;
            InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk};
            AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(ICommunityUserExtensionImpl.class));
            C21247617yh c21247617yh = new C21247617yh("webcast.data.User");
            ArrayList arrayList = new ArrayList();
            Class cls = new Class[]{IBaseUser.class}[0];
            if (cls instanceof Class) {
                arrayList.add(cls);
            }
            ArrayList arrayList2 = new ArrayList();
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[0];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList2.add(interfaceC21252217zR);
            }
            LIZJ = new C21247817yj(ICommunityUserExtensionImpl.class, c21247617yh, arrayList, arrayList2, aObjectS332S0100000_43LIZIZ);
        }
    }
}
