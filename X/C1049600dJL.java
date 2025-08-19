package X;

import android.content.Context;
import android.content.res.Resources;
import android.net.Uri;
import androidx.fragment.app.Fragment;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.bullet.base.BulletSdk;
import com.bytedance.ies.bullet.service.base.api.IBulletUIComponent;
import com.bytedance.ies.bullet.service.base.router.config.RouterOpenConfig;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.scene.Scene;
import com.google.gson.JsonObject;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.comment.CommentServiceImpl;
import com.ss.android.ugc.aweme.comment.api.bravo.config.BravoInputConfig;
import com.ss.android.ugc.aweme.comment.api.bravo.config.RichEditorConfig;
import com.ss.android.ugc.aweme.comment.keyboard.multi.items.AudioMultiItem;
import com.ss.android.ugc.aweme.comment.lottery.LotteryApi;
import com.ss.android.ugc.aweme.comment.lottery.LotteryManager;
import com.ss.android.ugc.aweme.comment.lottery.LotteryStatusResponse;
import com.ss.android.ugc.aweme.comment.model.MulItemData;
import com.ss.android.ugc.aweme.comment.param.CommentInputParam;
import com.ss.android.ugc.aweme.comment.root.CommentRoot;
import com.ss.android.ugc.aweme.comment.services.CommentService;
import com.ss.android.ugc.aweme.comment.ui.InputFunctionConfig;
import io.reactivex.Observer;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import okhttp3.MediaType;
import okhttp3.RequestBody;

/* renamed from: X.0dJL, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1049600dJL {
    public final InterfaceC1049520dJD LIZ;
    public String LIZIZ;
    public final List<InterfaceC1049590dJK> LIZJ;
    public final List<InterfaceC1049590dJK> LIZLLL;
    public final Keva LJ;
    public final int LJFF;
    public final String LJI;
    public final String LJII;

    public final boolean LIZ() {
        InputFunctionConfig inputConfig;
        InterfaceC1049520dJD interfaceC1049520dJD;
        CommentRoot<?> group;
        boolean z = false;
        if (AccountProxyService.userService().getCurUser().getIsShowFansLuckyDraw() == 1 && (interfaceC1049520dJD = this.LIZ) != null && (group = interfaceC1049520dJD.getGroup()) != null && group.LJ()) {
            List<InterfaceC1049590dJK> listLIZJ = LIZJ();
            if (listLIZJ == null || listLIZJ.isEmpty()) {
                z = true;
            }
            return !z;
        }
        InterfaceC1049520dJD interfaceC1049520dJD2 = this.LIZ;
        if (interfaceC1049520dJD2 != null && (inputConfig = interfaceC1049520dJD2.getInputConfig()) != null && inputConfig.isMultiDisabled()) {
            return false;
        }
        List<InterfaceC1049590dJK> listLIZJ2 = LIZJ();
        if (listLIZJ2 == null || listLIZJ2.isEmpty()) {
            z = true;
        }
        return !z;
    }

    public final List<InterfaceC1049590dJK> LIZJ() {
        String str;
        List<InterfaceC1049590dJK> list;
        CommentRoot<?> group;
        InterfaceC1049520dJD interfaceC1049520dJD = this.LIZ;
        if (interfaceC1049520dJD != null && (group = interfaceC1049520dJD.getGroup()) != null) {
            str = group.LIZ;
        } else {
            str = null;
        }
        String str2 = this.LIZIZ;
        if (str2 == null || str2.length() == 0 || !StringsKt__StringsJVMKt.equals$default(this.LIZIZ, str, false, 2, null)) {
            this.LIZIZ = str;
        } else {
            List<InterfaceC1049590dJK> list2 = this.LIZLLL;
            if (list2 == null || list2.isEmpty()) {
            }
            return this.LIZLLL;
        }
        List<InterfaceC1049590dJK> list3 = this.LIZLLL;
        if (list3 != null) {
            ((ArrayList) list3).clear();
        }
        for (InterfaceC1049590dJK interfaceC1049590dJK : this.LIZJ) {
            if (interfaceC1049590dJK.canShow() && (list = this.LIZLLL) != null) {
                ((ArrayList) list).add(interfaceC1049590dJK);
            }
        }
        return this.LIZLLL;
    }

    public C1049600dJL(final InterfaceC1049520dJD interfaceC1049520dJD) {
        CommentInputParam commentInputParam;
        BravoInputConfig bravoInputConfig;
        RichEditorConfig richEditorConfig;
        this.LIZ = interfaceC1049520dJD;
        if (interfaceC1049520dJD == null) {
            new ArrayList();
        } else {
            C1055130dSG c1055130dSGYd = interfaceC1049520dJD.yd();
            if (c1055130dSGYd == null || (commentInputParam = c1055130dSGYd.h) == null || (bravoInputConfig = commentInputParam.LJIIJ) == null || (richEditorConfig = bravoInputConfig.getRichEditorConfig()) == null || (customMultiItems = richEditorConfig.getCustomMultiItems()) == null) {
            }
            ArrayList arrayListArrayListOf = CollectionsKt__CollectionsKt.arrayListOf(new InterfaceC1049590dJK(interfaceC1049520dJD) { // from class: X.0dJQ
                public final InterfaceC1049520dJD LIZ;

                @Override // X.InterfaceC1049590dJK
                public final void LIZ() {
                }

                @Override // X.InterfaceC1049590dJK
                public final String LIZJ() {
                    return "picture";
                }

                @Override // X.InterfaceC1049590dJK
                public final void LIZLLL() {
                }

                @Override // X.InterfaceC1049590dJK
                public final boolean canShow() {
                    return false;
                }

                @Override // X.InterfaceC1049590dJK
                public final void onShow() {
                }

                @Override // X.InterfaceC1049590dJK
                public final String tag() {
                    return "image";
                }

                @Override // X.InterfaceC1049590dJK
                public final MulItemData LIZIZ() {
                    MulItemData mulItemData = new MulItemData();
                    mulItemData.LJIILL(R.drawable.__res_0x7f080876);
                    mulItemData.LJIILLIIL(R.string.__res_0x7f1109cd);
                    mulItemData.LJIIIZ(R.string.__res_0x7f1109a0);
                    return mulItemData;
                }

                @Override // X.InterfaceC1049590dJK
                public final void onItemClick() {
                    InterfaceC840750Wrm interfaceC840750Wrm;
                    C840730Wrk c840730Wrk = InterfaceC840750Wrm.LLZZZIL;
                    InterfaceC1049520dJD interfaceC1049520dJD2 = this.LIZ;
                    Fragment fragmentJd = null;
                    if (interfaceC1049520dJD2 != null) {
                        fragmentJd = interfaceC1049520dJD2.Jd();
                    }
                    c840730Wrk.getClass();
                    if (fragmentJd != null && (interfaceC840750Wrm = (InterfaceC840750Wrm) C1056400dUJ.LIZ(InterfaceC840750Wrm.class, fragmentJd)) != null) {
                        interfaceC840750Wrm.m91(false, false);
                    }
                }

                {
                    this.LIZ = interfaceC1049520dJD;
                }
            }, new AudioMultiItem(interfaceC1049520dJD), new InterfaceC1049590dJK(interfaceC1049520dJD) { // from class: X.0dJP
                public final InterfaceC1049520dJD LIZ;

                @Override // X.InterfaceC1049590dJK
                public final void LIZ() {
                }

                @Override // X.InterfaceC1049590dJK
                public final String LIZJ() {
                    return "public_group";
                }

                @Override // X.InterfaceC1049590dJK
                public final void LIZLLL() {
                }

                @Override // X.InterfaceC1049590dJK
                public final void onShow() {
                }

                @Override // X.InterfaceC1049590dJK
                public final String tag() {
                    return "group_chat";
                }

                @Override // X.InterfaceC1049590dJK
                public final void onItemClick() {
                    InterfaceC1049000dIN interfaceC1049000dIN;
                    C1048980dIL c1048980dIL = InterfaceC1049000dIN.LLZZLLIL;
                    InterfaceC1049520dJD interfaceC1049520dJD2 = this.LIZ;
                    Fragment fragmentJd = null;
                    if (interfaceC1049520dJD2 != null) {
                        fragmentJd = interfaceC1049520dJD2.Jd();
                    }
                    c1048980dIL.getClass();
                    if (fragmentJd != null && (interfaceC1049000dIN = (InterfaceC1049000dIN) C1056400dUJ.LIZ(InterfaceC1049000dIN.class, fragmentJd)) != null) {
                        interfaceC1049000dIN.onClick();
                    }
                }

                @Override // X.InterfaceC1049590dJK
                public final MulItemData LIZIZ() {
                    MulItemData mulItemData = new MulItemData();
                    mulItemData.LJIILL(R.drawable.__res_0x7f080847);
                    mulItemData.LJIILJJIL(Integer.valueOf(R.color.TextSecondary));
                    mulItemData.LJIILLIIL(R.string.__res_0x7f1109cc);
                    mulItemData.LJIIIZ(R.string.__res_0x7f110989);
                    return mulItemData;
                }

                @Override // X.InterfaceC1049590dJK
                public final boolean canShow() {
                    InterfaceC1049000dIN interfaceC1049000dIN;
                    C1048980dIL c1048980dIL = InterfaceC1049000dIN.LLZZLLIL;
                    InterfaceC1049520dJD interfaceC1049520dJD2 = this.LIZ;
                    Fragment fragmentJd = null;
                    if (interfaceC1049520dJD2 != null) {
                        fragmentJd = interfaceC1049520dJD2.Jd();
                    }
                    c1048980dIL.getClass();
                    if (fragmentJd != null && (interfaceC1049000dIN = (InterfaceC1049000dIN) C1056400dUJ.LIZ(InterfaceC1049000dIN.class, fragmentJd)) != null) {
                        return interfaceC1049000dIN.Hk0();
                    }
                    return false;
                }

                {
                    this.LIZ = interfaceC1049520dJD;
                }
            }, new InterfaceC1049590dJK(interfaceC1049520dJD) { // from class: X.0dJR
                public final InterfaceC1049520dJD LIZ;

                @Override // X.InterfaceC1049590dJK
                public final void LIZ() {
                }

                @Override // X.InterfaceC1049590dJK
                public final String LIZJ() {
                    return "lottery";
                }

                @Override // X.InterfaceC1049590dJK
                public final void onShow() {
                }

                @Override // X.InterfaceC1049590dJK
                public final String tag() {
                    return "lottery";
                }

                @Override // X.InterfaceC1049590dJK
                public final boolean canShow() {
                    CommentRoot<?> group;
                    InterfaceC1049520dJD interfaceC1049520dJD2 = this.LIZ;
                    if (interfaceC1049520dJD2 == null || (group = interfaceC1049520dJD2.getGroup()) == null || !group.LJ() || AccountProxyService.userService().getCurUser().getIsShowFansLuckyDraw() != 1) {
                        return false;
                    }
                    return true;
                }

                /* JADX WARN: Removed duplicated region for block: B:9:0x0042  */
                @Override // X.InterfaceC1049590dJK
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final com.ss.android.ugc.aweme.comment.model.MulItemData LIZIZ() {
                    /*
                        r3 = this;
                        com.ss.android.ugc.aweme.comment.model.MulItemData r2 = new com.ss.android.ugc.aweme.comment.model.MulItemData
                        r2.<init>()
                        r0 = 2131232887(0x7f080877, float:1.8081896E38)
                        r2.LJIILL(r0)
                        r0 = 2131823055(0x7f1109cf, float:1.9278899E38)
                        r2.LJIILLIIL(r0)
                        r0 = 2131823072(0x7f1109e0, float:1.9278933E38)
                        r2.LJIIIZ(r0)
                        r2.LJIIL()
                        java.lang.String r0 = com.ss.android.ugc.aweme.comment.lottery.LotteryManager.LIZ
                        boolean r0 = com.ss.android.ugc.aweme.comment.lottery.LotteryManager.LJFF
                        if (r0 == 0) goto L42
                        kotlin.Lazy r0 = com.ss.android.ugc.aweme.comment.lottery.LotteryManager.LJI
                        java.lang.Object r1 = r0.getValue()
                        com.bytedance.keva.Keva r1 = (com.bytedance.keva.Keva) r1
                        java.lang.String r0 = "<get-repo>(...)"
                        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
                        int r1 = com.ss.android.ugc.aweme.comment.lottery.LotteryManager.LIZIZ(r1)
                        r0 = 3
                        if (r1 >= r0) goto L42
                        r0 = 1
                    L35:
                        r2.LJIILIIL(r0)
                        r0 = 2131823070(0x7f1109de, float:1.927893E38)
                        r2.LJIIJ(r0)
                        r2.LJIIJJI()
                        return r2
                    L42:
                        r0 = 0
                        goto L35
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.C1049660dJR.LIZIZ():com.ss.android.ugc.aweme.comment.model.MulItemData");
                }

                @Override // X.InterfaceC1049590dJK
                public final void LIZLLL() {
                    String str = LotteryManager.LIZ;
                    if (LotteryManager.LJFF) {
                        Lazy lazy = LotteryManager.LJI;
                        Keva keva = (Keva) lazy.getValue();
                        Intrinsics.checkNotNullExpressionValue(keva, "<get-repo>(...)");
                        int iLIZIZ = LotteryManager.LIZIZ(keva);
                        if (iLIZIZ < 3) {
                            Keva keva2 = (Keva) lazy.getValue();
                            Intrinsics.checkNotNullExpressionValue(keva2, "<get-repo>(...)");
                            int i = iLIZIZ + 1;
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("point_show_time");
                            sb.append(AccountProxyService.userService().getCurUserId());
                            keva2.storeInt(StringBuilderCache.release(sb), i);
                            return;
                        }
                        LotteryManager.LJFF = false;
                    }
                }

                @Override // X.InterfaceC1049590dJK
                public final void onItemClick() {
                    String str;
                    CommentRoot<?> group;
                    String str2 = LotteryManager.LIZ;
                    final InterfaceC1049520dJD interfaceC1049520dJD2 = this.LIZ;
                    if (!LotteryManager.LJ) {
                        JsonObject jsonObject = new JsonObject();
                        jsonObject.addProperty(Scene.SCENE_SERVICE, (Number) 1);
                        jsonObject.addProperty("pre_check", (Number) 1);
                        jsonObject.addProperty("check_level", (Number) 0);
                        if (interfaceC1049520dJD2 == null || (group = interfaceC1049520dJD2.getGroup()) == null || (str = group.LIZ) == null) {
                            str = "";
                        }
                        jsonObject.addProperty("gid", str);
                        RequestBody requestBodyCreate = RequestBody.create(MediaType.parse("application/json; charset=UTF-8"), jsonObject.toString());
                        LotteryApi lotteryApi = (LotteryApi) LotteryManager.LJII.getValue();
                        Intrinsics.checkNotNull(requestBodyCreate);
                        lotteryApi.getLotteryStatus(requestBodyCreate).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new Observer<LotteryStatusResponse>() { // from class: X.0dJT
                            @Override // io.reactivex.Observer
                            public final void onComplete() {
                            }

                            @Override // io.reactivex.Observer
                            public final void onSubscribe(Disposable disposable) {
                                Intrinsics.checkNotNullParameter(disposable, "disposable");
                                LotteryManager.LJ = true;
                            }

                            /* JADX WARN: Removed duplicated region for block: B:26:0x005d  */
                            @Override // io.reactivex.Observer
                            /*
                                Code decompiled incorrectly, please refer to instructions dump.
                                To view partially-correct add '--show-bad-code' argument
                            */
                            public final void onError(java.lang.Throwable r7) throws android.content.res.Resources.NotFoundException {
                                /*
                                    r6 = this;
                                    java.lang.String r0 = "e"
                                    kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
                                    boolean r0 = r7 instanceof com.ss.android.ugc.aweme.base.api.exceptions.server.ApiServerException
                                    r5 = 0
                                    r4 = -1
                                    if (r0 == 0) goto L5d
                                    com.ss.android.ugc.aweme.base.api.exceptions.server.ApiServerException r7 = (com.ss.android.ugc.aweme.base.api.exceptions.server.ApiServerException) r7
                                    java.lang.String r0 = r7.getErrorMsg()
                                    boolean r0 = android.text.TextUtils.isEmpty(r0)
                                    if (r0 != 0) goto L5d
                                    java.lang.String r1 = r7.getErrorMsg()
                                    int r3 = r7.getErrorCode()
                                L1f:
                                    X.0dJD r0 = r1
                                    if (r0 == 0) goto L5b
                                    android.content.Context r2 = r0.getContext()
                                L27:
                                    if (r1 != 0) goto L59
                                    X.0dJD r0 = r1
                                    if (r0 == 0) goto L40
                                    android.content.Context r0 = r0.getContext()
                                    if (r0 == 0) goto L40
                                    android.content.res.Resources r1 = r0.getResources()
                                    if (r1 == 0) goto L40
                                    r0 = 2131822917(0x7f110945, float:1.9278619E38)
                                    java.lang.String r5 = r1.getString(r0)
                                L40:
                                    com.bytedance.ies.dmt.ui.toast.DmtToast r0 = com.bytedance.ies.dmt.ui.toast.DmtToast.makeNeutralToast(r2, r5)
                                    r0.show()
                                    switch(r3) {
                                        case 3002209: goto L55;
                                        case 3002210: goto L57;
                                        default: goto L4a;
                                    }
                                L4a:
                                    java.lang.String r0 = com.ss.android.ugc.aweme.comment.lottery.LotteryManager.LIZ
                                    X.0dJD r0 = r1
                                    com.ss.android.ugc.aweme.comment.lottery.LotteryManager.LJFF(r0, r4)
                                    r0 = 0
                                    com.ss.android.ugc.aweme.comment.lottery.LotteryManager.LJ = r0
                                    return
                                L55:
                                    r4 = 3
                                    goto L4a
                                L57:
                                    r4 = 2
                                    goto L4a
                                L59:
                                    r5 = r1
                                    goto L40
                                L5b:
                                    r2 = r5
                                    goto L27
                                L5d:
                                    r1 = r5
                                    r3 = -1
                                    goto L1f
                                */
                                throw new UnsupportedOperationException("Method not decompiled: X.C1049680dJT.onError(java.lang.Throwable):void");
                            }

                            @Override // io.reactivex.Observer
                            public final void onNext(LotteryStatusResponse response) {
                                Context context;
                                String str3;
                                Intrinsics.checkNotNullParameter(response, "response");
                                InterfaceC1049520dJD interfaceC1049520dJD3 = interfaceC1049520dJD2;
                                if (interfaceC1049520dJD3 != null && (context = interfaceC1049520dJD3.getContext()) != null) {
                                    InterfaceC1049520dJD interfaceC1049520dJD4 = interfaceC1049520dJD2;
                                    String str4 = LotteryManager.LIZ;
                                    CommentRoot<?> group2 = interfaceC1049520dJD4.getGroup();
                                    if (group2 != null) {
                                        str3 = group2.LIZ;
                                    } else {
                                        str3 = null;
                                    }
                                    String enterFrom = interfaceC1049520dJD4.getEnterFrom();
                                    C1440650nU4 c1440650nU4 = new C1440650nU4("aweme://lynxview_popup?surl=https%3A%2F%2Flf-dy-sourcecdn-tos.bytegecko.com%2Fobj%2Fbyte-gurd-source%2F1325%2Fgecko%2Fresource%2Frelation_lynx_author_lottery%2Fpages%2Fcreate_draw%2Ftemplate.js&channel=relation_lynx_author_lottery&bundle=pages%2Fcreate_draw%2Ftemplate.js&close_by_gesture=1&close_by_mask=1&hide_nav_bar=1&mask_color=00000080&popup_enter_type=right&enable_font_scale=1&dynamic=1");
                                    c1440650nU4.LIZLLL("aweme_id", str3);
                                    c1440650nU4.LIZLLL("enter_from", enterFrom);
                                    CommentService.LIZ.getClass();
                                    int iPx2dip = UIUtils.px2dip(context, CommentServiceImpl.LLLL().LJJLIL(context));
                                    if (iPx2dip > 0) {
                                        c1440650nU4.LIZIZ("height", iPx2dip);
                                    } else {
                                        c1440650nU4.LIZIZ("height_percent", 73);
                                    }
                                    RouterOpenConfig routerOpenConfig = new RouterOpenConfig();
                                    routerOpenConfig.setUiLifecycleListener(new C543870LEo() { // from class: X.0dM6
                                        @Override // X.C543870LEo, com.bytedance.ies.bullet.service.base.api.IBulletUILifecycleListener
                                        public final void onClose(IBulletUIComponent component) {
                                            Intrinsics.checkNotNullParameter(component, "component");
                                            String str5 = LotteryManager.LIZ;
                                            LotteryManager.LIZLLL = false;
                                        }

                                        @Override // X.C543870LEo, com.bytedance.ies.bullet.service.base.api.IBulletUILifecycleListener
                                        public final void onOpen(IBulletUIComponent component) {
                                            Intrinsics.checkNotNullParameter(component, "component");
                                            String str5 = LotteryManager.LIZ;
                                            LotteryManager.LIZLLL = true;
                                        }
                                    });
                                    BulletSdk bulletSdk = BulletSdk.INSTANCE;
                                    Uri uri = Uri.parse(c1440650nU4.LJ());
                                    Intrinsics.checkNotNullExpressionValue(uri, "parse(...)");
                                    bulletSdk.open(context, uri, routerOpenConfig, "default_bid");
                                }
                                String str5 = LotteryManager.LIZ;
                                LotteryManager.LJFF(interfaceC1049520dJD2, 1);
                                LotteryManager.LJ = false;
                            }
                        });
                    }
                }

                {
                    this.LIZ = interfaceC1049520dJD;
                }
            });
            arrayListArrayListOf.addAll(customMultiItems);
            this.LIZJ = arrayListArrayListOf;
            this.LIZLLL = new ArrayList();
            Keva repo = Keva.getRepo("comment_multi_guide");
            Intrinsics.checkNotNullExpressionValue(repo, "getRepo(...)");
            this.LJ = repo;
            this.LJFF = 1;
            this.LJI = "cmt_input_multi_bubble_show_cnt";
            this.LJII = "cmt_input_multi_point_clicked";
        }
        List<InterfaceC1049590dJK> customMultiItems = CollectionsKt__CollectionsKt.emptyList();
        ArrayList arrayListArrayListOf2 = CollectionsKt__CollectionsKt.arrayListOf(new InterfaceC1049590dJK(interfaceC1049520dJD) { // from class: X.0dJQ
            public final InterfaceC1049520dJD LIZ;

            @Override // X.InterfaceC1049590dJK
            public final void LIZ() {
            }

            @Override // X.InterfaceC1049590dJK
            public final String LIZJ() {
                return "picture";
            }

            @Override // X.InterfaceC1049590dJK
            public final void LIZLLL() {
            }

            @Override // X.InterfaceC1049590dJK
            public final boolean canShow() {
                return false;
            }

            @Override // X.InterfaceC1049590dJK
            public final void onShow() {
            }

            @Override // X.InterfaceC1049590dJK
            public final String tag() {
                return "image";
            }

            @Override // X.InterfaceC1049590dJK
            public final MulItemData LIZIZ() {
                MulItemData mulItemData = new MulItemData();
                mulItemData.LJIILL(R.drawable.__res_0x7f080876);
                mulItemData.LJIILLIIL(R.string.__res_0x7f1109cd);
                mulItemData.LJIIIZ(R.string.__res_0x7f1109a0);
                return mulItemData;
            }

            @Override // X.InterfaceC1049590dJK
            public final void onItemClick() {
                InterfaceC840750Wrm interfaceC840750Wrm;
                C840730Wrk c840730Wrk = InterfaceC840750Wrm.LLZZZIL;
                InterfaceC1049520dJD interfaceC1049520dJD2 = this.LIZ;
                Fragment fragmentJd = null;
                if (interfaceC1049520dJD2 != null) {
                    fragmentJd = interfaceC1049520dJD2.Jd();
                }
                c840730Wrk.getClass();
                if (fragmentJd != null && (interfaceC840750Wrm = (InterfaceC840750Wrm) C1056400dUJ.LIZ(InterfaceC840750Wrm.class, fragmentJd)) != null) {
                    interfaceC840750Wrm.m91(false, false);
                }
            }

            {
                this.LIZ = interfaceC1049520dJD;
            }
        }, new AudioMultiItem(interfaceC1049520dJD), new InterfaceC1049590dJK(interfaceC1049520dJD) { // from class: X.0dJP
            public final InterfaceC1049520dJD LIZ;

            @Override // X.InterfaceC1049590dJK
            public final void LIZ() {
            }

            @Override // X.InterfaceC1049590dJK
            public final String LIZJ() {
                return "public_group";
            }

            @Override // X.InterfaceC1049590dJK
            public final void LIZLLL() {
            }

            @Override // X.InterfaceC1049590dJK
            public final void onShow() {
            }

            @Override // X.InterfaceC1049590dJK
            public final String tag() {
                return "group_chat";
            }

            @Override // X.InterfaceC1049590dJK
            public final void onItemClick() {
                InterfaceC1049000dIN interfaceC1049000dIN;
                C1048980dIL c1048980dIL = InterfaceC1049000dIN.LLZZLLIL;
                InterfaceC1049520dJD interfaceC1049520dJD2 = this.LIZ;
                Fragment fragmentJd = null;
                if (interfaceC1049520dJD2 != null) {
                    fragmentJd = interfaceC1049520dJD2.Jd();
                }
                c1048980dIL.getClass();
                if (fragmentJd != null && (interfaceC1049000dIN = (InterfaceC1049000dIN) C1056400dUJ.LIZ(InterfaceC1049000dIN.class, fragmentJd)) != null) {
                    interfaceC1049000dIN.onClick();
                }
            }

            @Override // X.InterfaceC1049590dJK
            public final MulItemData LIZIZ() {
                MulItemData mulItemData = new MulItemData();
                mulItemData.LJIILL(R.drawable.__res_0x7f080847);
                mulItemData.LJIILJJIL(Integer.valueOf(R.color.TextSecondary));
                mulItemData.LJIILLIIL(R.string.__res_0x7f1109cc);
                mulItemData.LJIIIZ(R.string.__res_0x7f110989);
                return mulItemData;
            }

            @Override // X.InterfaceC1049590dJK
            public final boolean canShow() {
                InterfaceC1049000dIN interfaceC1049000dIN;
                C1048980dIL c1048980dIL = InterfaceC1049000dIN.LLZZLLIL;
                InterfaceC1049520dJD interfaceC1049520dJD2 = this.LIZ;
                Fragment fragmentJd = null;
                if (interfaceC1049520dJD2 != null) {
                    fragmentJd = interfaceC1049520dJD2.Jd();
                }
                c1048980dIL.getClass();
                if (fragmentJd != null && (interfaceC1049000dIN = (InterfaceC1049000dIN) C1056400dUJ.LIZ(InterfaceC1049000dIN.class, fragmentJd)) != null) {
                    return interfaceC1049000dIN.Hk0();
                }
                return false;
            }

            {
                this.LIZ = interfaceC1049520dJD;
            }
        }, new InterfaceC1049590dJK(interfaceC1049520dJD) { // from class: X.0dJR
            public final InterfaceC1049520dJD LIZ;

            @Override // X.InterfaceC1049590dJK
            public final void LIZ() {
            }

            @Override // X.InterfaceC1049590dJK
            public final String LIZJ() {
                return "lottery";
            }

            @Override // X.InterfaceC1049590dJK
            public final void onShow() {
            }

            @Override // X.InterfaceC1049590dJK
            public final String tag() {
                return "lottery";
            }

            @Override // X.InterfaceC1049590dJK
            public final boolean canShow() {
                CommentRoot<?> group;
                InterfaceC1049520dJD interfaceC1049520dJD2 = this.LIZ;
                if (interfaceC1049520dJD2 == null || (group = interfaceC1049520dJD2.getGroup()) == null || !group.LJ() || AccountProxyService.userService().getCurUser().getIsShowFansLuckyDraw() != 1) {
                    return false;
                }
                return true;
            }

            @Override // X.InterfaceC1049590dJK
            public final MulItemData LIZIZ() {
                /*
                    this = this;
                    com.ss.android.ugc.aweme.comment.model.MulItemData r2 = new com.ss.android.ugc.aweme.comment.model.MulItemData
                    r2.<init>()
                    r0 = 2131232887(0x7f080877, float:1.8081896E38)
                    r2.LJIILL(r0)
                    r0 = 2131823055(0x7f1109cf, float:1.9278899E38)
                    r2.LJIILLIIL(r0)
                    r0 = 2131823072(0x7f1109e0, float:1.9278933E38)
                    r2.LJIIIZ(r0)
                    r2.LJIIL()
                    java.lang.String r0 = com.ss.android.ugc.aweme.comment.lottery.LotteryManager.LIZ
                    boolean r0 = com.ss.android.ugc.aweme.comment.lottery.LotteryManager.LJFF
                    if (r0 == 0) goto L42
                    kotlin.Lazy r0 = com.ss.android.ugc.aweme.comment.lottery.LotteryManager.LJI
                    java.lang.Object r1 = r0.getValue()
                    com.bytedance.keva.Keva r1 = (com.bytedance.keva.Keva) r1
                    java.lang.String r0 = "<get-repo>(...)"
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
                    int r1 = com.ss.android.ugc.aweme.comment.lottery.LotteryManager.LIZIZ(r1)
                    r0 = 3
                    if (r1 >= r0) goto L42
                    r0 = 1
                L35:
                    r2.LJIILIIL(r0)
                    r0 = 2131823070(0x7f1109de, float:1.927893E38)
                    r2.LJIIJ(r0)
                    r2.LJIIJJI()
                    return r2
                L42:
                    r0 = 0
                    goto L35
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C1049660dJR.LIZIZ():com.ss.android.ugc.aweme.comment.model.MulItemData");
            }

            @Override // X.InterfaceC1049590dJK
            public final void LIZLLL() {
                String str = LotteryManager.LIZ;
                if (LotteryManager.LJFF) {
                    Lazy lazy = LotteryManager.LJI;
                    Keva keva = (Keva) lazy.getValue();
                    Intrinsics.checkNotNullExpressionValue(keva, "<get-repo>(...)");
                    int iLIZIZ = LotteryManager.LIZIZ(keva);
                    if (iLIZIZ < 3) {
                        Keva keva2 = (Keva) lazy.getValue();
                        Intrinsics.checkNotNullExpressionValue(keva2, "<get-repo>(...)");
                        int i = iLIZIZ + 1;
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("point_show_time");
                        sb.append(AccountProxyService.userService().getCurUserId());
                        keva2.storeInt(StringBuilderCache.release(sb), i);
                        return;
                    }
                    LotteryManager.LJFF = false;
                }
            }

            @Override // X.InterfaceC1049590dJK
            public final void onItemClick() {
                String str;
                CommentRoot<?> group;
                String str2 = LotteryManager.LIZ;
                final InterfaceC1049520dJD interfaceC1049520dJD2 = this.LIZ;
                if (!LotteryManager.LJ) {
                    JsonObject jsonObject = new JsonObject();
                    jsonObject.addProperty(Scene.SCENE_SERVICE, (Number) 1);
                    jsonObject.addProperty("pre_check", (Number) 1);
                    jsonObject.addProperty("check_level", (Number) 0);
                    if (interfaceC1049520dJD2 == null || (group = interfaceC1049520dJD2.getGroup()) == null || (str = group.LIZ) == null) {
                        str = "";
                    }
                    jsonObject.addProperty("gid", str);
                    RequestBody requestBodyCreate = RequestBody.create(MediaType.parse("application/json; charset=UTF-8"), jsonObject.toString());
                    LotteryApi lotteryApi = (LotteryApi) LotteryManager.LJII.getValue();
                    Intrinsics.checkNotNull(requestBodyCreate);
                    lotteryApi.getLotteryStatus(requestBodyCreate).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new Observer<LotteryStatusResponse>() { // from class: X.0dJT
                        @Override // io.reactivex.Observer
                        public final void onComplete() {
                        }

                        @Override // io.reactivex.Observer
                        public final void onSubscribe(Disposable disposable) {
                            Intrinsics.checkNotNullParameter(disposable, "disposable");
                            LotteryManager.LJ = true;
                        }

                        @Override // io.reactivex.Observer
                        public final void onError(Throwable v) throws Resources.NotFoundException {
                            /*
                                this = this;
                                java.lang.String r0 = "e"
                                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
                                boolean r0 = r7 instanceof com.ss.android.ugc.aweme.base.api.exceptions.server.ApiServerException
                                r5 = 0
                                r4 = -1
                                if (r0 == 0) goto L5d
                                com.ss.android.ugc.aweme.base.api.exceptions.server.ApiServerException r7 = (com.ss.android.ugc.aweme.base.api.exceptions.server.ApiServerException) r7
                                java.lang.String r0 = r7.getErrorMsg()
                                boolean r0 = android.text.TextUtils.isEmpty(r0)
                                if (r0 != 0) goto L5d
                                java.lang.String r1 = r7.getErrorMsg()
                                int r3 = r7.getErrorCode()
                            L1f:
                                X.0dJD r0 = r1
                                if (r0 == 0) goto L5b
                                android.content.Context r2 = r0.getContext()
                            L27:
                                if (r1 != 0) goto L59
                                X.0dJD r0 = r1
                                if (r0 == 0) goto L40
                                android.content.Context r0 = r0.getContext()
                                if (r0 == 0) goto L40
                                android.content.res.Resources r1 = r0.getResources()
                                if (r1 == 0) goto L40
                                r0 = 2131822917(0x7f110945, float:1.9278619E38)
                                java.lang.String r5 = r1.getString(r0)
                            L40:
                                com.bytedance.ies.dmt.ui.toast.DmtToast r0 = com.bytedance.ies.dmt.ui.toast.DmtToast.makeNeutralToast(r2, r5)
                                r0.show()
                                switch(r3) {
                                    case 3002209: goto L55;
                                    case 3002210: goto L57;
                                    default: goto L4a;
                                }
                            L4a:
                                java.lang.String r0 = com.ss.android.ugc.aweme.comment.lottery.LotteryManager.LIZ
                                X.0dJD r0 = r1
                                com.ss.android.ugc.aweme.comment.lottery.LotteryManager.LJFF(r0, r4)
                                r0 = 0
                                com.ss.android.ugc.aweme.comment.lottery.LotteryManager.LJ = r0
                                return
                            L55:
                                r4 = 3
                                goto L4a
                            L57:
                                r4 = 2
                                goto L4a
                            L59:
                                r5 = r1
                                goto L40
                            L5b:
                                r2 = r5
                                goto L27
                            L5d:
                                r1 = r5
                                r3 = -1
                                goto L1f
                            */
                            throw new UnsupportedOperationException("Method not decompiled: X.C1049680dJT.onError(java.lang.Throwable):void");
                        }

                        @Override // io.reactivex.Observer
                        public final void onNext(LotteryStatusResponse response) {
                            Context context;
                            String str3;
                            Intrinsics.checkNotNullParameter(response, "response");
                            InterfaceC1049520dJD interfaceC1049520dJD3 = interfaceC1049520dJD2;
                            if (interfaceC1049520dJD3 != null && (context = interfaceC1049520dJD3.getContext()) != null) {
                                InterfaceC1049520dJD interfaceC1049520dJD4 = interfaceC1049520dJD2;
                                String str4 = LotteryManager.LIZ;
                                CommentRoot<?> group2 = interfaceC1049520dJD4.getGroup();
                                if (group2 != null) {
                                    str3 = group2.LIZ;
                                } else {
                                    str3 = null;
                                }
                                String enterFrom = interfaceC1049520dJD4.getEnterFrom();
                                C1440650nU4 c1440650nU4 = new C1440650nU4("aweme://lynxview_popup?surl=https%3A%2F%2Flf-dy-sourcecdn-tos.bytegecko.com%2Fobj%2Fbyte-gurd-source%2F1325%2Fgecko%2Fresource%2Frelation_lynx_author_lottery%2Fpages%2Fcreate_draw%2Ftemplate.js&channel=relation_lynx_author_lottery&bundle=pages%2Fcreate_draw%2Ftemplate.js&close_by_gesture=1&close_by_mask=1&hide_nav_bar=1&mask_color=00000080&popup_enter_type=right&enable_font_scale=1&dynamic=1");
                                c1440650nU4.LIZLLL("aweme_id", str3);
                                c1440650nU4.LIZLLL("enter_from", enterFrom);
                                CommentService.LIZ.getClass();
                                int iPx2dip = UIUtils.px2dip(context, CommentServiceImpl.LLLL().LJJLIL(context));
                                if (iPx2dip > 0) {
                                    c1440650nU4.LIZIZ("height", iPx2dip);
                                } else {
                                    c1440650nU4.LIZIZ("height_percent", 73);
                                }
                                RouterOpenConfig routerOpenConfig = new RouterOpenConfig();
                                routerOpenConfig.setUiLifecycleListener(new C543870LEo() { // from class: X.0dM6
                                    @Override // X.C543870LEo, com.bytedance.ies.bullet.service.base.api.IBulletUILifecycleListener
                                    public final void onClose(IBulletUIComponent component) {
                                        Intrinsics.checkNotNullParameter(component, "component");
                                        String str5 = LotteryManager.LIZ;
                                        LotteryManager.LIZLLL = false;
                                    }

                                    @Override // X.C543870LEo, com.bytedance.ies.bullet.service.base.api.IBulletUILifecycleListener
                                    public final void onOpen(IBulletUIComponent component) {
                                        Intrinsics.checkNotNullParameter(component, "component");
                                        String str5 = LotteryManager.LIZ;
                                        LotteryManager.LIZLLL = true;
                                    }
                                });
                                BulletSdk bulletSdk = BulletSdk.INSTANCE;
                                Uri uri = Uri.parse(c1440650nU4.LJ());
                                Intrinsics.checkNotNullExpressionValue(uri, "parse(...)");
                                bulletSdk.open(context, uri, routerOpenConfig, "default_bid");
                            }
                            String str5 = LotteryManager.LIZ;
                            LotteryManager.LJFF(interfaceC1049520dJD2, 1);
                            LotteryManager.LJ = false;
                        }
                    });
                }
            }

            {
                this.LIZ = interfaceC1049520dJD;
            }
        });
        arrayListArrayListOf2.addAll(customMultiItems);
        this.LIZJ = arrayListArrayListOf2;
        this.LIZLLL = new ArrayList();
        Keva repo2 = Keva.getRepo("comment_multi_guide");
        Intrinsics.checkNotNullExpressionValue(repo2, "getRepo(...)");
        this.LJ = repo2;
        this.LJFF = 1;
        this.LJI = "cmt_input_multi_bubble_show_cnt";
        this.LJII = "cmt_input_multi_point_clicked";
    }

    public static String LIZIZ(String str, InterfaceC1049590dJK interfaceC1049590dJK) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(str);
        sb.append('_');
        sb.append(interfaceC1049590dJK.tag());
        String strRelease = StringBuilderCache.release(sb);
        if (interfaceC1049590dJK.LIZIZ().LJII()) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(strRelease);
            sb2.append('_');
            sb2.append(AccountProxyService.userService().getCurUserId());
            return StringBuilderCache.release(sb2);
        }
        return strRelease;
    }
}
