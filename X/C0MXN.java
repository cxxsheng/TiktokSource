package X;

import X.C0MXN;
import X.C1736770vBg;
import X.C408980Fu1;
import X.C577040MdP;
import android.graphics.Bitmap;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.LruCache;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.im.core.model.Message;
import com.bytedance.im.core.model.UpdateMessageParam;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.awemepaas_adapt.DefaultChatRoomFlavorService;
import com.ss.android.ugc.aweme.awemepaas_adapt.IIMChatRoomFlavorService;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.feed.mapmode.utils.MapModeKtxKt;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.AdapterController;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.InjectionViewModelKt;
import com.ss.android.ugc.aweme.im.sdk.abtest.ImLongCoverRatioExperiment;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.media.EncryptUrlModel;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent;
import com.ss.android.ugc.aweme.im.sdk.common.FrescoLoadParams;
import com.ss.android.ugc.aweme.im.sdk.common.ImFrescoHelper;
import com.ss.android.ugc.aweme.im.sdk.media.utils.MediaHelper;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.setting.CameraPositionConfigMaxFrameSize;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.ALambdaS287S0300000_13;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0MXN, reason: invalid class name */
/* loaded from: classes6.dex */
public abstract class C0MXN<T extends C577040MdP<? extends BaseContent>> extends BasicViewHolder<T> {
    public final AdapterController<Message> M4;
    public final AbstractC1714740uc9 N4;

    public abstract String r4();

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0MXN(View itemView) {
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        this.M4 = (AdapterController) InjectionViewModelKt.LIZJ(this, "DelegateAdapter");
        InjectionViewModelKt.LIZJ(this, "recycler_view");
        this.N4 = (AbstractC1714740uc9) InjectionViewModelKt.LIZJ(this, "message_model");
    }

    public final void u4(View view, BaseContent content) {
        List<Message> listEmptyList;
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(content, "content");
        Message messageZ2 = Z2();
        AdapterController<Message> adapterController = this.M4;
        if (adapterController == null || (listEmptyList = adapterController.LJIILLIIL(AdapterController.TypeEnum.IN_MEMORY)) == null) {
            listEmptyList = CollectionsKt__CollectionsKt.emptyList();
        }
        AbstractC1714740uc9 abstractC1714740uc9 = this.N4;
        SessionInfo sessionInfo = this.n4;
        boolean z = this.itemView.getContext() instanceof FragmentActivity;
        C1732430v4g.LJIIIIZZ(messageZ2, view, false, listEmptyList, abstractC1714740uc9, sessionInfo);
    }

    public final void t4(View view, String str, Bundle bundle) {
        List<Message> listEmptyList;
        Intrinsics.checkNotNullParameter(view, "view");
        Message messageZ2 = Z2();
        AbstractC1714740uc9 abstractC1714740uc9 = this.N4;
        SessionInfo sessionInfo = this.n4;
        AdapterController<Message> adapterController = this.M4;
        if (adapterController == null || (listEmptyList = adapterController.LJIILLIIL(AdapterController.TypeEnum.IN_MEMORY)) == null) {
            listEmptyList = CollectionsKt__CollectionsKt.emptyList();
        }
        C1732430v4g.LJ(view, messageZ2, str, true, abstractC1714740uc9, sessionInfo, listEmptyList, bundle);
    }

    public final <C extends BaseContent & C0MXO, D extends C577040MdP<? super C>> void p4(SmartImageView smartImageView, D data, C content) {
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(content, "content");
        if (smartImageView == null) {
            return;
        }
        FrescoLoadParams frescoLoadParams = new FrescoLoadParams(smartImageView);
        frescoLoadParams.setUrlModel(content.getMediaCoverUrl());
        frescoLoadParams.setCallerId(r4());
        frescoLoadParams.setUsePrivate(C1754270vdu.LIZ().getProxy().userFrescoImPrivateCache());
        frescoLoadParams.setUseEncrypt(C1754270vdu.LIZ().getProxy().userFrescoImEncryptCache());
        ImFrescoHelper.LJJIJIIJI(frescoLoadParams);
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x005f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final <C extends com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent & X.C0MXP, D extends X.C577040MdP<? super C>> void o4(com.bytedance.lighten.loader.SmartImageView r17, D r18, C r19) {
        /*
            r16 = this;
            java.lang.String r0 = "data"
            r6 = r18
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
            java.lang.String r0 = "content"
            r7 = r19
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
            r5 = r17
            if (r5 != 0) goto L13
            return
        L13:
            r0 = r7
            X.0MXP r0 = (X.C0MXP) r0
            com.ss.android.ugc.aweme.im.sdk.chat.media.EncryptUrlModel r8 = r0.getMediaEncryptCoverUrl()
            int r1 = r7.getType()
            r0 = 2703(0xa8f, float:3.788E-42)
            r3 = 1
            r11 = 0
            r4 = r16
            if (r1 != r0) goto L61
            r0 = r7
            X.0MXO r0 = (X.C0MXO) r0
            com.ss.android.ugc.aweme.base.model.UrlModel r2 = r0.getMediaCoverUrl()
            if (r8 == 0) goto L5f
            java.lang.String r0 = ""
            boolean r0 = r8.hasUrlList(r0)
            if (r0 != r3) goto L5b
            r1 = 1
        L38:
            java.lang.String r0 = "still"
            boolean r0 = r8.hasUrlList(r0)
            if (r0 != r3) goto L5f
            if (r1 == 0) goto L5f
            r9 = 1
        L43:
            java.lang.String r10 = "still"
            r12 = 0
            X.04B1 r13 = new X.04B1
            if (r2 == 0) goto L58
            long r0 = r2.getSize()
        L4e:
            r13.<init>(r0)
            r15 = 1728(0x6c0, float:2.421E-42)
            r14 = r11
            q4(r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15)
            return
        L58:
            r0 = 0
            goto L4e
        L5b:
            r1 = 0
            if (r8 == 0) goto L5f
            goto L38
        L5f:
            r9 = 0
            goto L43
        L61:
            com.ss.android.ugc.aweme.im.sdk.chat.refactor.vh.story.opt.clarity.ClarityGear r2 = com.ss.android.ugc.aweme.im.sdk.utils.LongPictureLoadUtil.LJI(r7)
            if (r8 == 0) goto L88
            r1 = r8
        L68:
            java.lang.String r0 = r4.r4()
            com.ss.android.ugc.aweme.im.sdk.chat.refactor.vh.story.opt.clarity.ClarityGear r0 = X.C575400Mal.LIZ(r5, r2, r1, r0)
            java.lang.String r10 = r0.getSize()
            if (r8 == 0) goto L86
            boolean r0 = r8.hasUrlList(r10)
            if (r0 != r3) goto L86
            r9 = 1
        L7d:
            r12 = 0
            r15 = 1984(0x7c0, float:2.78E-42)
            r13 = r12
            r14 = r11
            q4(r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15)
            return
        L86:
            r9 = 0
            goto L7d
        L88:
            X.0MSd r1 = new X.0MSd
            r1.<init>()
            goto L68
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C0MXN.o4(com.bytedance.lighten.loader.SmartImageView, X.0MdP, com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent):void");
    }

    public static void s4(C0MXJ c0mxj, View view, String awemeId, String itemId) {
        c0mxj.getClass();
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(awemeId, "awemeId");
        Intrinsics.checkNotNullParameter(itemId, "itemId");
        IIMChatRoomFlavorService iIMChatRoomFlavorServiceLIZLLL = DefaultChatRoomFlavorService.LIZLLL();
        c0mxj.Z2();
        AdapterController<Message> adapterController = c0mxj.M4;
        if (adapterController == null || adapterController.LJIILLIIL(AdapterController.TypeEnum.IN_MEMORY) == null) {
            CollectionsKt__CollectionsKt.emptyList();
        }
        iIMChatRoomFlavorServiceLIZLLL.LIZ(awemeId, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void q4(final C0MXN c0mxn, final SmartImageView smartImageView, final C577040MdP item, final BaseContent baseContent, final EncryptUrlModel encryptUrlModel, boolean z, final String size, boolean z2, String str, C04B1 c04b1, boolean z3, int i) {
        UrlModel urlModelLJ;
        C1746200vQt c1746200vQt;
        Bitmap.Config config;
        C04B1 c04b12 = c04b1;
        final String str2 = str;
        final boolean z4 = z2;
        if ((i & 64) != 0) {
            z4 = false;
        }
        if ((i & 128) != 0) {
            str2 = null;
        }
        if ((i & 256) != 0) {
            c04b12 = null;
        }
        if ((i & 1024) != 0) {
            z3 = false;
        }
        c0mxn.getClass();
        if (!z) {
            if (encryptUrlModel == null) {
                IMLog.LIZJ("encryptUrlModel null");
                smartImageView.setImageURI("");
                return;
            } else {
                encryptUrlModel.fetchUrlList(size, new InterfaceC558320LoJ(c0mxn) { // from class: com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.BasicMediaViewHolder$doLoadEncryptPicture$1
                    public final /* synthetic */ C0MXN<C577040MdP<? extends BaseContent>> LIZ;

                    /* JADX WARN: Type inference failed for: r2v0, types: [X.0MdP, java.lang.Object] */
                    @Override // X.InterfaceC558320LoJ
                    public final void onFailure(Throwable t2) {
                        Intrinsics.checkNotNullParameter(t2, "t");
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("Failed fetching url_list! oid = ");
                        sb.append(encryptUrlModel.getOid());
                        sb.append(", size: ");
                        sb.append(size);
                        IMLog.LIZJ(StringBuilderCache.release(sb));
                        MapModeKtxKt.runOnUiThread(this, 0L, new ALambdaS287S0300000_13((C0MXN) this.LIZ, (C0MXN<C577040MdP<? extends BaseContent>>) item, (Object) smartImageView, (SmartImageView) 10));
                    }

                    /* JADX WARN: Type inference failed for: r0v10, types: [X.0MXR, java.lang.Object] */
                    /* JADX WARN: Type inference failed for: r0v3, types: [X.0MXR, java.lang.Object] */
                    /* JADX WARN: Type inference failed for: r0v8, types: [X.0MXR, java.lang.Object] */
                    /* JADX WARN: Type inference failed for: r2v0, types: [X.0MdP, java.lang.Object] */
                    /* JADX WARN: Type inference failed for: r3v0, types: [com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent, java.lang.Object] */
                    @Override // X.InterfaceC558320LoJ
                    public final void LIZ(C408980Fu1 result) {
                        Intrinsics.checkNotNullParameter(result, "result");
                        if (Intrinsics.areEqual(this.LIZ.Z2().getUuid(), item.LIZ.getUuid())) {
                            C0MXN.q4(this.LIZ, smartImageView, item, baseContent, encryptUrlModel, true, size, z4, str2, null, true, CameraPositionConfigMaxFrameSize.DEFAULT);
                        } else {
                            IMLog.LIZJ("currentMessage has changed");
                        }
                        item.LIZ.updateContent(baseContent);
                        Message message = item.LIZ;
                        UpdateMessageParam.LJIIIIZZ.getClass();
                        C1736770vBg.LJJIFFI(message, UpdateMessageParam.LJIIJ);
                    }

                    {
                        this.LIZ = c0mxn;
                    }
                });
                return;
            }
        }
        smartImageView.getHierarchy().setOverlayImage(c04b12);
        smartImageView.getHierarchy().setProgressBarImage((Drawable) null);
        FrescoLoadParams frescoLoadParams = new FrescoLoadParams(smartImageView);
        frescoLoadParams.setUsePrivate(C1754270vdu.LIZ().getProxy().userFrescoImPrivateCache());
        frescoLoadParams.setUseEncrypt(C1754270vdu.LIZ().getProxy().userFrescoImEncryptCache());
        Intrinsics.checkNotNull(item, "null cannot be cast to non-null type T of com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.BasicMediaViewHolder");
        Intrinsics.checkNotNullParameter(item, "item");
        Intrinsics.checkNotNullParameter(size, "size");
        Object obj = (BaseContent) item.LIZJ();
        if (obj instanceof C0MXP) {
            urlModelLJ = C0MGX.LJ(((C0MXP) obj).getMediaCoverUrl(size), null);
        } else {
            urlModelLJ = C0MGX.LJ(null, null);
        }
        frescoLoadParams.setUrlModel(urlModelLJ);
        frescoLoadParams.setCallerId(c0mxn.r4());
        List<C1746200vQt> listLJIIJJI = item.LJIIJJI();
        if (listLJIIJJI != null) {
            c1746200vQt = (C1746200vQt) CollectionsKt___CollectionsKt.firstOrNull((List) listLJIIJJI);
        } else {
            c1746200vQt = null;
        }
        C0MXO c0mxo = (C0MXO) baseContent;
        float mediaCoverWidth = c0mxo.getMediaCoverWidth();
        float mediaCoverHeight = c0mxo.getMediaCoverHeight();
        if (mediaCoverWidth > 0.0f && mediaCoverHeight > 0.0f && !ImLongCoverRatioExperiment.LIZ(mediaCoverWidth, mediaCoverHeight)) {
            C575410Mam.LIZ(smartImageView, frescoLoadParams, c1746200vQt);
        }
        if (z4) {
            config = Bitmap.Config.ARGB_8888;
        } else {
            config = Bitmap.Config.RGB_565;
        }
        frescoLoadParams.setConfig(config);
        frescoLoadParams.LJJIIJ = new ColorDrawable(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(c0mxn.itemView.getContext(), R.color.__res_0x7f060040));
        frescoLoadParams.setFrescoDisplayListener(null);
        frescoLoadParams.LJIIL = null;
        frescoLoadParams.setAutoPlayAnimations(true);
        if (!TextUtils.isEmpty(str2)) {
            frescoLoadParams.setLowUrl(str2);
            if (!z3 && c1746200vQt != null) {
                ImFrescoHelper.LJIIIZ(c1746200vQt, smartImageView, frescoLoadParams, null, null, false);
                return;
            } else {
                ImFrescoHelper.loadFresco(frescoLoadParams);
                return;
            }
        }
        LruCache<String, String> lruCache = C0MGX.LIZ;
        Message msg = item.LIZ;
        Intrinsics.checkNotNullParameter(msg, "msg");
        String strLIZ = C0MGX.LIZ(C0MGX.LIZLLL(baseContent, msg, false));
        if (!TextUtils.isEmpty(strLIZ)) {
            frescoLoadParams.setLowUrl(strLIZ);
            MediaHelper.INSTANCE.getClass();
            if (MediaHelper.LIZIZ > 0 && MediaHelper.LIZJ > 0) {
                frescoLoadParams.LJIILL = MediaHelper.LIZIZ;
                frescoLoadParams.LJIILLIIL = MediaHelper.LIZJ;
            }
            if (!z3 && c1746200vQt != null) {
                ImFrescoHelper.LJIIIZ(c1746200vQt, smartImageView, frescoLoadParams, null, null, false);
                return;
            } else {
                ImFrescoHelper.loadFresco(frescoLoadParams);
                return;
            }
        }
        if (!z3 && c1746200vQt != null) {
            ImFrescoHelper.LJIIIZ(c1746200vQt, smartImageView, frescoLoadParams, null, null, true);
        } else {
            ImFrescoHelper.LJJIJIIJI(frescoLoadParams);
        }
    }
}
