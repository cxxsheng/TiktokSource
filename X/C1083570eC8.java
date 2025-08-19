package X;

import android.os.Bundle;
import android.text.TextUtils;
import android.util.LruCache;
import android.view.View;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdkapi.ILiveLongPressPanelService;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.familiar.feed.api.FeedPinchService;
import com.ss.android.ugc.aweme.feed.long_press_panel.model.LongPressPanelContext;
import com.ss.android.ugc.aweme.feed.long_press_panel.model.LongPressPanelParams;
import com.ss.android.ugc.aweme.feed.long_press_panel.ui.framework.LongPressPanelIMShareView;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.im.IMProxy;
import com.ss.android.ugc.aweme.im.service.callbacks.Callback;
import com.ss.android.ugc.aweme.im.service.experiment.IMShareVideoSuccessMobFixExp;
import com.ss.android.ugc.aweme.im.service.experiment.ImTakeSameStyleAddBtnSetting;
import com.ss.android.ugc.aweme.im.service.model.IMContact;
import com.ss.android.ugc.aweme.model.TextExtraStruct;
import com.ss.android.ugc.aweme.privacy.service.PrivacyPermissionService;
import com.ss.android.ugc.aweme.service.RelationService;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import java.util.Iterator;
import java.util.List;
import java.util.UUID;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS84S0210000_24;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0eC8, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1083570eC8 {
    public static final LruCache<String, String> LJIILIIL = new LruCache<>(5);
    public final Aweme LIZ;
    public final LongPressPanelParams LIZIZ;
    public final LongPressPanelContext LIZJ;
    public final IMContact LIZLLL;
    public final SharePackage LJ;
    public final Function1<Boolean, Unit> LJFF;
    public final SharePackage LJI;
    public final String LJII;
    public final String LJIIIIZZ;
    public boolean LJIIIZ;
    public boolean LJIIJ;
    public boolean LJIIJJI;
    public final String LJIIL;

    public final boolean LIZJ() {
        ILiveLongPressPanelService iLiveLongPressPanelService = (ILiveLongPressPanelService) ServiceManager.getService(ILiveLongPressPanelService.class);
        if ((iLiveLongPressPanelService == null || !iLiveLongPressPanelService.isNewLiveLongPressPanelEnable()) && this.LIZ.isLive()) {
            return true;
        }
        return false;
    }

    public final boolean LIZLLL() {
        if (!TextUtils.equals(this.LIZIZ.y.getItemType(), "pic") && !TextUtils.equals(this.LIZIZ.y.getItemType(), "story_video")) {
            return false;
        }
        return true;
    }

    public final void LJ(LongPressPanelIMShareView v) {
        Intrinsics.checkNotNullParameter(v, "v");
        if (LIZLLL() && !IMProxy.get().getShareService().LJLIL(this.LIZIZ.y, this.LIZLLL)) {
            return;
        }
        C2255111D8g.LIZIZ.LJI(new C1D8Q(this.LIZ, CollectionsKt__CollectionsKt.mutableListOf(this.LIZLLL), new ALambdaS84S0210000_24(this, PrivacyPermissionService.LIZIZ.LIZ(this.LIZ), v, 0)));
    }

    public final void LIZ(final View v) {
        final String strLIZJ;
        String str;
        String strRelease;
        Intrinsics.checkNotNullParameter(v, "v");
        if (Intrinsics.areEqual(this.LJI.getItemType(), "aweme")) {
            RelationService.INSTANCE.feedService().LJIIL(this.LJI.getExtras().getString("aid"), "share");
        }
        this.LIZIZ.y.getExtras().putInt("key_message_source", 0);
        this.LIZIZ.y.getExtras().putString("process_id", UUID.randomUUID().toString());
        final String string = this.LIZIZ.y.getExtras().getString("enter_from");
        if (string == null) {
            string = this.LIZIZ.b;
        }
        if (this.LIZIZ.LIZJ().length() == 0) {
            strLIZJ = "long_press";
        } else {
            strLIZJ = this.LIZIZ.LIZJ();
        }
        String str2 = "";
        if (TextUtils.equals(this.LJIIL, "text")) {
            this.LIZIZ.y.getExtras().putString("rec_share_content_type", "text");
            String str3 = LJIILIIL.get(this.LIZ.getAid());
            if (str3 != null) {
                String desc = this.LIZ.getDesc();
                if (desc == null) {
                    desc = "";
                }
                List<TextExtraStruct> textExtra = this.LIZ.getTextExtra();
                if (textExtra != null) {
                    Iterator<T> it = textExtra.iterator();
                    while (it.hasNext()) {
                        String hashTagName = ((TextExtraStruct) it.next()).getHashTagName();
                        if (hashTagName != null) {
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append('#');
                            sb.append(hashTagName);
                            sb.append(' ');
                            if (StringsKt__StringsKt.contains$default((CharSequence) desc, (CharSequence) StringBuilderCache.release(sb), false, 2, (Object) null)) {
                                StringBuilder sb2 = StringBuilderCache.get();
                                sb2.append('#');
                                sb2.append(hashTagName);
                                sb2.append(' ');
                                desc = StringsKt__StringsJVMKt.replace$default(desc, StringBuilderCache.release(sb2), "", false, 4, (Object) null);
                            } else {
                                StringBuilder sb3 = StringBuilderCache.get();
                                sb3.append('#');
                                sb3.append(hashTagName);
                                if (StringsKt__StringsKt.contains$default((CharSequence) desc, (CharSequence) StringBuilderCache.release(sb3), false, 2, (Object) null)) {
                                    StringBuilder sb4 = StringBuilderCache.get();
                                    sb4.append('#');
                                    sb4.append(hashTagName);
                                    desc = StringsKt__StringsJVMKt.replace$default(desc, StringBuilderCache.release(sb4), "", false, 4, (Object) null);
                                }
                            }
                        }
                    }
                }
                if (TextUtils.isEmpty(desc)) {
                    StringBuilder sb5 = StringBuilderCache.get();
                    sb5.append("分享给你: ");
                    sb5.append(str3);
                    sb5.append(" 点击链接看看吧！");
                    strRelease = StringBuilderCache.release(sb5);
                } else {
                    StringBuilder sb6 = StringBuilderCache.get();
                    sb6.append("分享给你: ");
                    sb6.append(desc);
                    sb6.append(' ');
                    sb6.append(str3);
                    sb6.append(" 点击链接看看吧！");
                    strRelease = StringBuilderCache.release(sb6);
                }
                this.LIZIZ.y.getExtras().putString("rec_share_content", strRelease);
            }
        }
        if (!IMShareVideoSuccessMobFixExp.LIZ()) {
            this.LIZIZ.y.getExtras().putBoolean("ignore_pipe_line_video_success_report", true);
        } else {
            this.LIZIZ.y.getExtras().remove("ignore_pipe_line_video_success_report");
        }
        if (ImTakeSameStyleAddBtnSetting.LIZ()) {
            Bundle extras = this.LIZIZ.y.getExtras();
            Aweme aweme = this.LIZ;
            if (aweme != null && (str = (String) aweme.getOtherParam("sticker_id")) != null) {
                str2 = str;
            }
            extras.putString("sticker_id", str2);
        }
        C1027220cjF.LIZIZ().getShareService().LJIIIIZZ(this.LIZIZ.y.getExtras().getString("ecom_share_track_params"), this.LIZIZ.y.getItemType(), "chat_merge", "chat_merge", string, CollectionsKt__CollectionsJVMKt.listOf(this.LIZLLL));
        IMProxy.get().getShareService().LJJIJ(v.getContext(), this.LIZLLL, this.LIZIZ.y, new Callback() { // from class: X.0eCC
            /* JADX WARN: Removed duplicated region for block: B:109:0x02c4  */
            /* JADX WARN: Removed duplicated region for block: B:115:0x02f0  */
            /* JADX WARN: Removed duplicated region for block: B:131:0x0340  */
            /* JADX WARN: Removed duplicated region for block: B:133:0x0347  */
            /* JADX WARN: Removed duplicated region for block: B:136:0x0363  */
            /* JADX WARN: Removed duplicated region for block: B:139:0x0374  */
            /* JADX WARN: Removed duplicated region for block: B:142:0x03a3  */
            /* JADX WARN: Removed duplicated region for block: B:152:0x03e8  */
            /* JADX WARN: Removed duplicated region for block: B:155:0x03f5  */
            /* JADX WARN: Removed duplicated region for block: B:177:0x0444  */
            /* JADX WARN: Removed duplicated region for block: B:185:0x046a  */
            /* JADX WARN: Removed duplicated region for block: B:188:0x0495  */
            /* JADX WARN: Removed duplicated region for block: B:191:0x04e5  */
            /* JADX WARN: Removed duplicated region for block: B:204:0x0564  */
            /* JADX WARN: Removed duplicated region for block: B:207:0x057c  */
            /* JADX WARN: Removed duplicated region for block: B:210:0x05a2  */
            /* JADX WARN: Removed duplicated region for block: B:213:0x061c  */
            /* JADX WARN: Removed duplicated region for block: B:220:0x065f  */
            /* JADX WARN: Removed duplicated region for block: B:223:0x066b  */
            /* JADX WARN: Removed duplicated region for block: B:229:0x06d7  */
            /* JADX WARN: Removed duplicated region for block: B:246:0x0783  */
            /* JADX WARN: Removed duplicated region for block: B:249:0x0794  */
            /* JADX WARN: Removed duplicated region for block: B:252:0x07be  */
            /* JADX WARN: Removed duplicated region for block: B:255:0x07d8  */
            /* JADX WARN: Removed duplicated region for block: B:258:0x07e7  */
            /* JADX WARN: Removed duplicated region for block: B:265:0x080e  */
            /* JADX WARN: Removed duplicated region for block: B:268:0x081e  */
            /* JADX WARN: Removed duplicated region for block: B:269:0x0823  */
            /* JADX WARN: Removed duplicated region for block: B:270:0x0825  */
            /* JADX WARN: Removed duplicated region for block: B:273:0x0838  */
            /* JADX WARN: Removed duplicated region for block: B:274:0x083b  */
            /* JADX WARN: Removed duplicated region for block: B:275:0x083e  */
            /* JADX WARN: Removed duplicated region for block: B:277:0x085c  */
            /* JADX WARN: Removed duplicated region for block: B:279:0x08ab  */
            /* JADX WARN: Removed duplicated region for block: B:280:0x08af  */
            /* JADX WARN: Removed duplicated region for block: B:281:0x08b2  */
            /* JADX WARN: Removed duplicated region for block: B:282:0x08b5  */
            /* JADX WARN: Removed duplicated region for block: B:283:0x08b9  */
            /* JADX WARN: Removed duplicated region for block: B:289:0x08d0 A[Catch: all -> 0x0911, TryCatch #0 {all -> 0x0911, blocks: (B:287:0x08c6, B:289:0x08d0, B:290:0x08d4, B:291:0x08e9, B:293:0x08ef, B:295:0x0901, B:297:0x090b), top: B:328:0x08c6 }] */
            /* JADX WARN: Removed duplicated region for block: B:293:0x08ef A[Catch: all -> 0x0911, TryCatch #0 {all -> 0x0911, blocks: (B:287:0x08c6, B:289:0x08d0, B:290:0x08d4, B:291:0x08e9, B:293:0x08ef, B:295:0x0901, B:297:0x090b), top: B:328:0x08c6 }] */
            /* JADX WARN: Removed duplicated region for block: B:296:0x0909  */
            /* JADX WARN: Removed duplicated region for block: B:322:0x09b7  */
            /* JADX WARN: Removed duplicated region for block: B:342:? A[RETURN, SYNTHETIC] */
            @Override // com.ss.android.ugc.aweme.im.service.callbacks.Callback
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void run(java.lang.Object r34) throws org.json.JSONException {
                /*
                    Method dump skipped, instructions count: 2546
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C1083610eCC.run(java.lang.Object):void");
            }
        });
    }

    public final C1082860eAz LIZIZ(View view, String str, String str2) {
        C1082860eAz c1082860eAz = new C1082860eAz();
        c1082860eAz.LIZ = this.LIZ;
        c1082860eAz.LIZIZ = this.LIZLLL;
        c1082860eAz.LIZJ = str;
        c1082860eAz.LIZLLL = str2;
        c1082860eAz.LJ = "";
        LongPressPanelParams longPressPanelParams = this.LIZIZ;
        c1082860eAz.LJFF = longPressPanelParams.h;
        c1082860eAz.LJI = longPressPanelParams.i;
        c1082860eAz.LJII = this.LJI.getExtras().getString("request_id");
        c1082860eAz.LJIIIIZZ = Integer.valueOf(FeedPinchService.INSTANCE.isFromPinchStableView(view.getContext(), str, this.LIZ));
        c1082860eAz.LJIIIZ = this.LJI.getExtras().getString("click_btn");
        return c1082860eAz;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C1083570eC8(Aweme mAweme, LongPressPanelParams pParams, LongPressPanelContext pContext, IMContact contact, SharePackage sharePackage, Function1<? super Boolean, Unit> function1) {
        Intrinsics.checkNotNullParameter(mAweme, "mAweme");
        Intrinsics.checkNotNullParameter(pParams, "pParams");
        Intrinsics.checkNotNullParameter(pContext, "pContext");
        Intrinsics.checkNotNullParameter(contact, "contact");
        this.LIZ = mAweme;
        this.LIZIZ = pParams;
        this.LIZJ = pContext;
        this.LIZLLL = contact;
        this.LJ = sharePackage;
        this.LJFF = function1;
        this.LJI = pParams.y;
        this.LJII = pParams.b;
        this.LJIIIIZZ = pParams.LIZJ();
        this.LJIIJJI = true;
        this.LJIIL = "aweme";
    }
}
