package X;

import Y.ACListenerS43S0100000_6;
import Y.AObjectS146S0100000_6;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.airbnb.lottie.LottieAnimationView;
import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.live.base.model.feed.FeedItem;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.room.IRoomService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdkapi.depend.live.ILiveRoomService;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.ies.sdk.widgets.NextLiveData;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenConfig;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.core.converter.BaseImageUrlModel;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0B2X, reason: invalid class name */
/* loaded from: classes52.dex */
public final class C0B2X extends C0B2R {
    public final SmartImageView j;
    public final FrameLayout k;
    public final LottieAnimationView l;

    /* renamed from: m, reason: collision with root package name */
    public final TextView f1373m;
    public final TextView n;
    public boolean o;

    /* JADX WARN: Can't wrap try/catch for region: R(60:4|(1:8)|9|(1:11)(1:151)|12|(61:14|(0)(1:20)|21|(2:(1:26)|27)(1:148)|28|(1:147)(1:32)|33|(1:35)|36|(1:38)(1:146)|39|(1:41)(1:145)|42|(1:44)(1:144)|45|(1:47)(1:143)|48|(1:52)|(1:54)|55|(1:59)|60|(1:64)|65|(1:67)(1:142)|68|(3:70|(1:72)(1:141)|73)|74|(3:78|(1:82)|83)|84|(1:140)(1:88)|89|(3:91|(1:97)|98)|99|(3:101|(1:103)|104)|105|(1:107)(1:139)|108|(3:132|(1:138)(1:136)|137)(1:112)|113|(1:117)|118|(1:124)|125|(1:131)(1:129)|130|185|152|(1:157)(1:156)|158|(1:174)|164|(1:173)(9:168|(1:170)|172|177|(1:179)|180|(1:182)|183|184)|171|172|177|(0)|180|(0)|183|184)(1:149)|150|21|(0)(0)|28|(2:30|147)(0)|33|(0)|36|(0)(0)|39|(0)(0)|42|(0)(0)|45|(0)(0)|48|(2:50|52)|(0)|55|(2:57|59)|60|(2:62|64)|65|(0)(0)|68|(0)|74|(3:76|78|(3:80|82|83)(0))|84|(2:86|140)(0)|89|(0)|99|(0)|105|(0)(0)|108|(3:110|132|(3:134|138|137)(0))(0)|113|(2:115|117)(0)|118|(2:120|124)(0)|125|(2:127|131)(0)|130|185|152|(4:154|157|158|(4:160|174|164|(4:166|173|171|172)(0))(0))(0)|177|(0)|180|(0)|183|184) */
    /* JADX WARN: Code restructure failed: missing block: B:175:0x0334, code lost:
    
        r6 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:176:0x0335, code lost:
    
        com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r6, "c.b.a.li.f.dra5.sin23.vie.roo37", "lcovi", "java/lang/Exception", com.bytedance.common.profilesdk.ProfileManager.VERSION);
     */
    /* JADX WARN: Removed duplicated region for block: B:101:0x01bd  */
    /* JADX WARN: Removed duplicated region for block: B:107:0x01d6  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x022f  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x0244  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x0279  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x027c  */
    /* JADX WARN: Removed duplicated region for block: B:138:0x029f  */
    /* JADX WARN: Removed duplicated region for block: B:139:0x02a2  */
    /* JADX WARN: Removed duplicated region for block: B:140:0x02a6  */
    /* JADX WARN: Removed duplicated region for block: B:142:0x02ad  */
    /* JADX WARN: Removed duplicated region for block: B:143:0x02b1  */
    /* JADX WARN: Removed duplicated region for block: B:144:0x02b5  */
    /* JADX WARN: Removed duplicated region for block: B:145:0x02b9  */
    /* JADX WARN: Removed duplicated region for block: B:146:0x02bd  */
    /* JADX WARN: Removed duplicated region for block: B:147:0x02c1  */
    /* JADX WARN: Removed duplicated region for block: B:148:0x02c4  */
    /* JADX WARN: Removed duplicated region for block: B:157:0x02e8 A[Catch: Exception -> 0x0334, TryCatch #0 {Exception -> 0x0334, blocks: (B:152:0x02d1, B:154:0x02db, B:158:0x02ea, B:160:0x02f5, B:162:0x02ff, B:164:0x0305, B:166:0x0312, B:168:0x0318, B:170:0x031e, B:171:0x0322, B:172:0x0326, B:173:0x032a, B:174:0x032f, B:157:0x02e8), top: B:185:0x02d1 }] */
    /* JADX WARN: Removed duplicated region for block: B:173:0x032a A[Catch: Exception -> 0x0334, TryCatch #0 {Exception -> 0x0334, blocks: (B:152:0x02d1, B:154:0x02db, B:158:0x02ea, B:160:0x02f5, B:162:0x02ff, B:164:0x0305, B:166:0x0312, B:168:0x0318, B:170:0x031e, B:171:0x0322, B:172:0x0326, B:173:0x032a, B:174:0x032f, B:157:0x02e8), top: B:185:0x02d1 }] */
    /* JADX WARN: Removed duplicated region for block: B:174:0x032f A[Catch: Exception -> 0x0334, TRY_LEAVE, TryCatch #0 {Exception -> 0x0334, blocks: (B:152:0x02d1, B:154:0x02db, B:158:0x02ea, B:160:0x02f5, B:162:0x02ff, B:164:0x0305, B:166:0x0312, B:168:0x0318, B:170:0x031e, B:171:0x0322, B:172:0x0326, B:173:0x032a, B:174:0x032f, B:157:0x02e8), top: B:185:0x02d1 }] */
    /* JADX WARN: Removed duplicated region for block: B:179:0x0342  */
    /* JADX WARN: Removed duplicated region for block: B:182:0x0357  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0055  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0070  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0079  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00b6  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00c1  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00da  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0118  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x0153  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x0164  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x0189  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x01a2  */
    @Override // X.C0B2R
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void l2() throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 899
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C0B2X.l2():void");
    }

    @Override // X.C0B2R
    public final void h2(int i, FeedItem feedItem) {
        String title;
        String remarkNameOrRealNickName;
        long id;
        Room currentRoomFromRoomContext;
        NextLiveData<Long> nextLiveData;
        ImageModel cover;
        User owner;
        Intrinsics.checkNotNullParameter(feedItem, "feedItem");
        this.h = feedItem;
        this.i = i;
        this.g = feedItem.getRoom();
        Lighten.init(LightenConfig.newBuilder(C1621630sBy.LJI()).build());
        TextView textView = this.f1373m;
        Room room = this.g;
        List<String> list = null;
        if (room != null) {
            title = room.getTitle();
        } else {
            title = null;
        }
        textView.setText(title);
        TextView textView2 = this.n;
        StringBuilder sb = StringBuilderCache.get();
        sb.append('@');
        Room room2 = this.g;
        if (room2 != null && (owner = room2.getOwner()) != null) {
            remarkNameOrRealNickName = owner.getRemarkNameOrRealNickName();
        } else {
            remarkNameOrRealNickName = null;
        }
        sb.append(remarkNameOrRealNickName);
        textView2.setText(StringBuilderCache.release(sb));
        this.k.setVisibility(8);
        Room room3 = this.g;
        if (room3 != null && (cover = room3.getCover()) != null) {
            list = cover.mUrls;
        }
        LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(new BaseImageUrlModel(list));
        lightenImageRequestBuilderLoad.into(this.j);
        lightenImageRequestBuilderLoad.display();
        UtilityKotlinExtentionsKt.LJIJI(this.l);
        UtilityKotlinExtentionsKt.LJIJI(this.k);
        this.l.pauseAnimation();
        this.o = false;
        i2();
        C285840B2d c285840B2d = this.b;
        C286060B2z c286060B2z = c285840B2d.b;
        if (c286060B2z != null && (nextLiveData = c286060B2z.e) != null) {
            nextLiveData.observe(c285840B2d.c, new AObjectS146S0100000_6(this, 138));
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.j, new ACListenerS43S0100000_6(this, 624));
        Room room4 = this.g;
        if (room4 != null) {
            Room currentRoomFromRoomContext2 = ((ILiveRoomService) ServiceManager.LJIIJ(IRoomService.class)).getCurrentRoomFromRoomContext();
            if (currentRoomFromRoomContext2 != null) {
                id = currentRoomFromRoomContext2.getId();
            } else {
                id = 0;
            }
            if (id == room4.getId() && (currentRoomFromRoomContext = ((ILiveRoomService) ServiceManager.LJIIJ(IRoomService.class)).getCurrentRoomFromRoomContext()) != null && !currentRoomFromRoomContext.withAggregateColumn) {
                UtilityKotlinExtentionsKt.LJIL(this.l);
                UtilityKotlinExtentionsKt.LJIL(this.k);
                this.l.playAnimation();
                this.o = true;
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0B2X(View rootView, C285840B2d adapter, RecyclerView recyclerView, C286050B2y c286050B2y) {
        super(rootView, adapter, recyclerView, c286050B2y);
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        Intrinsics.checkNotNullParameter(adapter, "adapter");
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id.ydw);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.j = (SmartImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id.ydz);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.k = (FrameLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id.yd5);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        this.l = (LottieAnimationView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id.ydv);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, "findViewById(...)");
        this.f1373m = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id.yd6);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5, "findViewById(...)");
        this.n = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id.o3q);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id.o8__res_0x7f0a6552);
    }
}
