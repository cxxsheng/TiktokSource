package X;

import Y.AConsumerS99S0100000_12;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.base.api.exceptions.server.ApiServerException;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.im.STShareResponse;
import com.ss.android.ugc.aweme.im.STShootResult;
import com.ss.android.ugc.aweme.im.compatible.CommonNetApiUtil;
import com.ss.android.ugc.aweme.im.sdk.chat.media.EncryptUrlModel;
import com.ss.android.ugc.aweme.im.sdk.chat.setting.AIGroupItem;
import com.ss.android.ugc.aweme.im.sdk.chat.setting.ImShootTogetherSetting;
import com.ss.android.ugc.aweme.im.sdk.chat.shoottogether.flow.base.FlowModuleTag;
import com.ss.android.ugc.aweme.im.sdk.chat.shoottogether.flow.context.STAIModelResult;
import com.ss.android.ugc.aweme.im.sdk.model.AiPortraitSlotDetailStruct;
import com.ss.android.ugc.aweme.im.sdk.model.AiPortraitSlotRoleType;
import com.ss.android.ugc.aweme.im.sdk.model.ShootTogetherMob;
import com.ss.android.ugc.aweme.im.sdk.relations.newpanel.mangguo.MangoContactSelectHelper;
import com.ss.android.ugc.aweme.im.sdk.relations.newpanel.mangguo.entrance.MangoTopEntrance;
import com.ss.android.ugc.aweme.im.service.model.IMContact;
import com.ss.android.ugc.aweme.im.service.model.mango.MangoClickInfo;
import com.ss.android.ugc.aweme.im.service.model.mango.MangoShareOutInfo;
import com.ss.android.ugc.aweme.im.service.model.mango.MangoShareTaskInfo;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.aweme.im.thread.ImThreadManager;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import io.reactivex.Observer;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS589S0200000_13;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0MHs, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C570170MHs extends AbstractC570130MHo {
    public final C0MHR LIZIZ;

    @Override // X.AbstractC570130MHo
    public final FlowModuleTag LIZ() {
        return FlowModuleTag.SELECT_PANEL;
    }

    public C570170MHs(C0MHR params) {
        Intrinsics.checkNotNullParameter(params, "params");
        this.LIZIZ = params;
    }

    @Override // X.AbstractC570130MHo
    public final void LIZIZ(final C0MHC flowContext, Object obj) {
        C0MHB c0mhb;
        String strLIZIZ;
        Intrinsics.checkNotNullParameter(flowContext, "flowContext");
        if ((flowContext instanceof C0MHB) && (c0mhb = (C0MHB) flowContext) != null) {
            if (StringExtKt.isNotNullOrEmpty(c0mhb.LJ)) {
                InterfaceC570160MHr interfaceC570160MHr = this.LIZ;
                if (interfaceC570160MHr != null) {
                    interfaceC570160MHr.LIZ(this, null);
                }
                IMModuleTag iMModuleTag = IMModuleTag.SHOOT_TOGETHER;
                StringBuilder sb = StringBuilderCache.get();
                sb.append(FlowModuleTag.SELECT_PANEL.getValue());
                sb.append(" return, realFlowContext?.conversationId = ");
                sb.append(c0mhb.LJ);
                IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
                return;
            }
            FragmentActivity fragmentActivityLIZ = c0mhb.LIZ();
            if (fragmentActivityLIZ == null) {
                InterfaceC570160MHr interfaceC570160MHr2 = this.LIZ;
                if (interfaceC570160MHr2 != null) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append(FlowModuleTag.SELECT_PANEL.getValue());
                    sb2.append(", no activity");
                    interfaceC570160MHr2.LIZIZ(this, StringBuilderCache.release(sb2));
                    return;
                }
                return;
            }
            C570200MHv c570200MHv = new C570200MHv();
            String str = this.LIZIZ.LIZIZ;
            if (str != null) {
                c570200MHv.LIZ.LIZJ = str;
            }
            MangoClickInfo mangoClickInfo = new MangoClickInfo();
            mangoClickInfo.setNeedEnter(false);
            mangoClickInfo.setNeedWithText(true);
            mangoClickInfo.setNeedHalfFloatAfterSendMessage(this.LIZIZ.LIZLLL);
            mangoClickInfo.setHideSnackBar(true);
            C575850MbU c575850MbU = c570200MHv.LIZ;
            c575850MbU.LJIIJ = mangoClickInfo;
            c575850MbU.LJ = this.LIZIZ.LIZJ;
            c575850MbU.LJIIL = new InterfaceC1831370xeG() { // from class: X.0MHj
                @Override // X.InterfaceC1831370xeG
                public final boolean LIZ(View view, IMContact iMContact, Function0<Unit> function0) {
                    if (iMContact == null) {
                        return false;
                    }
                    IMModuleTag iMModuleTag2 = IMModuleTag.SHOOT_TOGETHER;
                    StringBuilder sb3 = StringBuilderCache.get();
                    this.LIZ.getClass();
                    sb3.append(FlowModuleTag.SELECT_PANEL.getValue());
                    sb3.append("interceptClickItem contact= ");
                    sb3.append(iMContact.getSingleId());
                    IMLog2.LJIIJ(iMModuleTag2, StringBuilderCache.release(sb3), null);
                    if (((C0MHB) flowContext).LJIIIZ.containsKey(iMContact.getSingleId())) {
                        return true;
                    }
                    String singleId = iMContact.getSingleId();
                    ((C0MHB) flowContext).LJIIIZ.put(singleId, new C570030MHe(iMContact, function0));
                    C570170MHs c570170MHs = this.LIZ;
                    InterfaceC570160MHr interfaceC570160MHr3 = c570170MHs.LIZ;
                    if (interfaceC570160MHr3 != null) {
                        interfaceC570160MHr3.LIZ(c570170MHs, singleId);
                    }
                    return true;
                }
            };
            AIGroupItem aIGroupItem = c0mhb.LJFF;
            if (aIGroupItem != null) {
                C0MI9 c0mi9LJFF = ImShootTogetherSetting.LIZIZ().LJFF();
                if (c0mi9LJFF == null || (strLIZIZ = c0mi9LJFF.LIZIZ()) == null) {
                    strLIZIZ = "和朋友一起玩转百变风格";
                }
                c570200MHv.LIZ.LJIILJJIL = new MangoTopEntrance("邀请朋友拍 AI 合照", strLIZIZ, aIGroupItem.getImageUrl());
            }
            C575850MbU c575850MbU2 = c570200MHv.LIZ;
            c575850MbU2.LIZLLL = 4;
            String str2 = c0mhb.LIZIZ;
            String str3 = c0mhb.LIZJ;
            c575850MbU2.LJFF = str2;
            c575850MbU2.LJI = str3;
            c575850MbU2.LIZIZ = Intrinsics.areEqual(Boolean.FALSE, Boolean.TRUE);
            C570190MHu c570190MHu = c0mhb.LJIILL;
            if (c570190MHu != null) {
                MangoShareTaskInfo mangoShareTaskInfo = new MangoShareTaskInfo();
                mangoShareTaskInfo.setTaskId(c570190MHu.LIZIZ());
                mangoShareTaskInfo.setTaskGroup(c570190MHu.LIZ());
                mangoShareTaskInfo.setTaskToken(c570190MHu.LIZJ());
                c570200MHv.LIZ.LJIIIIZZ = mangoShareTaskInfo;
            }
            c570200MHv.LIZ.LJII = MapsKt__MapsKt.hashMapOf(TuplesKt.to("chat_game_type", "group_photo"), TuplesKt.to("activity_name", "group_photo"));
            if (this.LIZIZ.LIZ) {
                MangoShareOutInfo mangoShareOutInfo = new MangoShareOutInfo();
                mangoShareOutInfo.setActivityType("AIGroupPhotoActive");
                mangoShareOutInfo.setExt(MapsKt__MapsKt.hashMapOf(TuplesKt.to("activity_name", "group_photo")));
                c570200MHv.LIZ.LJIIIZ = mangoShareOutInfo;
                final UUID uuidRandomUUID = UUID.randomUUID();
                c570200MHv.LIZ.LJIILIIL = new InterfaceC1843730xyC() { // from class: X.0MH3
                    /* JADX WARN: Multi-variable type inference failed */
                    /* JADX WARN: Type inference failed for: r4v5, types: [X.0MH4, java.lang.Object] */
                    @Override // X.InterfaceC1843730xyC
                    public final void LIZ(int i, Function2 function2) {
                        UrlModel urlModel;
                        C0L8R c0l8r;
                        AiPortraitSlotDetailStruct aiPortraitSlotDetailStruct;
                        String styleId;
                        String imageUrl;
                        String title;
                        Integer numValueOf;
                        Integer numValueOf2;
                        EncryptUrlModel encryptUrlModel;
                        Integer width;
                        Integer height;
                        IMModuleTag iMModuleTag2 = IMModuleTag.SHOOT_TOGETHER;
                        StringBuilder sb3 = StringBuilderCache.get();
                        this.LIZ.getClass();
                        sb3.append(FlowModuleTag.SELECT_PANEL.getValue());
                        sb3.append(", interceptClickItem");
                        Map<String, String> extra = null;
                        IMLog2.LJIIJ(iMModuleTag2, StringBuilderCache.release(sb3), null);
                        C570170MHs c570170MHs = this.LIZ;
                        C0MHB flowContext2 = (C0MHB) flowContext;
                        String string = uuidRandomUUID.toString();
                        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                        final ALambdaS589S0200000_13 aLambdaS589S0200000_13 = new ALambdaS589S0200000_13(this.LIZ, (C570170MHs) function2, (Function2<? super String, ? super String, Unit>) 13);
                        c570170MHs.getClass();
                        Intrinsics.checkNotNullParameter(flowContext2, "flowContext");
                        STShootResult sTShootResult = flowContext2.LJI;
                        if (sTShootResult != null) {
                            urlModel = sTShootResult.getUrlModel();
                        } else {
                            urlModel = null;
                        }
                        if ((urlModel instanceof EncryptUrlModel) && (encryptUrlModel = (EncryptUrlModel) urlModel) != null) {
                            String oid = encryptUrlModel.getOid();
                            String skey = encryptUrlModel.getSkey();
                            String md5 = encryptUrlModel.getMd5();
                            STShootResult sTShootResult2 = flowContext2.LJI;
                            if (sTShootResult2 != null) {
                                width = sTShootResult2.getWidth();
                            } else {
                                width = null;
                            }
                            STShootResult sTShootResult3 = flowContext2.LJI;
                            if (sTShootResult3 != null) {
                                height = sTShootResult3.getHeight();
                            } else {
                                height = null;
                            }
                            c0l8r = new C0L8R(oid, skey, md5, width, height);
                        } else {
                            c0l8r = null;
                        }
                        STAIModelResult sTAIModelResult = flowContext2.LJII;
                        if (sTAIModelResult != null) {
                            aiPortraitSlotDetailStruct = new AiPortraitSlotDetailStruct(C0FQE.LIZ(), Integer.valueOf(AiPortraitSlotRoleType.AiPortraitSlotRoleTypeInitiator.getValue()), sTAIModelResult.getModelId());
                        } else {
                            aiPortraitSlotDetailStruct = null;
                        }
                        AIGroupItem aIGroupItem2 = flowContext2.LJFF;
                        if (aIGroupItem2 != null) {
                            styleId = aIGroupItem2.getStyleId();
                            imageUrl = aIGroupItem2.getImageUrl();
                            title = aIGroupItem2.getTitle();
                            numValueOf = Integer.valueOf(aIGroupItem2.getType());
                            numValueOf2 = Integer.valueOf(aIGroupItem2.getMemberCount());
                            extra = aIGroupItem2.getExtra();
                        } else {
                            styleId = null;
                            imageUrl = null;
                            title = null;
                            numValueOf = null;
                            numValueOf2 = null;
                        }
                        ?? r4 = new Object(new C569910MGs(null, null, styleId, numValueOf, title, imageUrl, numValueOf2, aiPortraitSlotDetailStruct, c0l8r, null, extra), string, new ShootTogetherMob(flowContext2.LIZIZ, flowContext2.LIZJ)) { // from class: X.0MH4

                            @SerializedName("share_info")
                            public final C569910MGs LIZ;

                            @SerializedName("idempotent_id")
                            public final String LIZIZ;

                            @SerializedName("track")
                            public final ShootTogetherMob LIZJ;

                            public final boolean equals(Object obj2) {
                                if (this == obj2) {
                                    return true;
                                }
                                if (!(obj2 instanceof C0MH4)) {
                                    return false;
                                }
                                C0MH4 c0mh4 = (C0MH4) obj2;
                                return Intrinsics.areEqual(this.LIZ, c0mh4.LIZ) && Intrinsics.areEqual(this.LIZIZ, c0mh4.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c0mh4.LIZJ);
                            }

                            public final int hashCode() {
                                C569910MGs c569910MGs = this.LIZ;
                                int iHashCode = (((c569910MGs == null ? 0 : c569910MGs.hashCode()) * 31) + this.LIZIZ.hashCode()) * 31;
                                ShootTogetherMob shootTogetherMob = this.LIZJ;
                                return iHashCode + (shootTogetherMob != null ? shootTogetherMob.hashCode() : 0);
                            }

                            public final String toString() {
                                StringBuilder sb4 = StringBuilderCache.get();
                                sb4.append("STShareRequestBody(shareInfo=");
                                sb4.append(this.LIZ);
                                sb4.append(", idempotentId=");
                                sb4.append(this.LIZIZ);
                                sb4.append(", mob=");
                                sb4.append(this.LIZJ);
                                sb4.append(')');
                                return StringBuilderCache.release(sb4);
                            }

                            {
                                Intrinsics.checkNotNullParameter(string, "idempotentId");
                                this.LIZ = c569910MGs;
                                this.LIZIZ = string;
                                this.LIZJ = shootTogetherMob;
                            }
                        };
                        final long jCurrentTimeMillis = System.currentTimeMillis();
                        CommonNetApiUtil.LIZ.mixPhotoShare(r4).subscribeOn(ImThreadManager.LIZLLL()).observeOn(AndroidSchedulers.mainThread()).doOnNext(new AConsumerS99S0100000_12((Object) r4, 45)).doOnError(new AConsumerS99S0100000_12((Object) r4, 46)).subscribe(new Observer<STShareResponse>() { // from class: X.0MH6
                            @Override // io.reactivex.Observer
                            public final void onComplete() {
                            }

                            @Override // io.reactivex.Observer
                            public final void onSubscribe(Disposable d) {
                                Intrinsics.checkNotNullParameter(d, "d");
                            }

                            @Override // io.reactivex.Observer
                            public final void onNext(STShareResponse sTShareResponse) {
                                String string2;
                                STShareResponse t2 = sTShareResponse;
                                Intrinsics.checkNotNullParameter(t2, "t");
                                long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
                                List<InterfaceC393770FPg> list = C398700FdR.LIZ;
                                C398700FdR.LIZ("im/mix_photo/share/", "share_info", true, null, null, null, Long.valueOf(jCurrentTimeMillis2), null);
                                Function2<String, String, Unit> function22 = aLambdaS589S0200000_13;
                                if (function22 != null) {
                                    Long lLJJLIIIJLLLLLLLZ = t2.LJJLIIIJLLLLLLLZ();
                                    if (lLJJLIIIJLLLLLLLZ != null) {
                                        string2 = lLJJLIIIJLLLLLLLZ.toString();
                                    } else {
                                        string2 = null;
                                    }
                                    function22.invoke(string2, t2.LJJLIIIJLJLI());
                                }
                            }

                            @Override // io.reactivex.Observer
                            public final void onError(Throwable e) {
                                Object rawResponse;
                                BaseResponse baseResponse;
                                Integer numValueOf3;
                                ApiServerException apiServerException;
                                Intrinsics.checkNotNullParameter(e, "e");
                                long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
                                Integer numValueOf4 = null;
                                if ((e instanceof ApiServerException) && (apiServerException = (ApiServerException) e) != null) {
                                    rawResponse = apiServerException.getRawResponse();
                                } else {
                                    rawResponse = null;
                                }
                                if (rawResponse instanceof BaseResponse) {
                                    baseResponse = (BaseResponse) rawResponse;
                                } else {
                                    baseResponse = null;
                                }
                                List<InterfaceC393770FPg> list = C398700FdR.LIZ;
                                if (baseResponse != null) {
                                    numValueOf3 = Integer.valueOf(baseResponse.error_code);
                                    numValueOf4 = Integer.valueOf(baseResponse.status_code);
                                } else {
                                    numValueOf3 = null;
                                }
                                C398700FdR.LIZ("im/mix_photo_game/", "share_info", false, null, numValueOf3, numValueOf4, Long.valueOf(jCurrentTimeMillis2), null);
                            }
                        });
                    }
                };
            }
            IMModuleTag iMModuleTag2 = IMModuleTag.SHOOT_TOGETHER;
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append(FlowModuleTag.SELECT_PANEL.getValue());
            sb3.append(", startMangoContactSelectPanel, flowContext.context = ");
            sb3.append(fragmentActivityLIZ.getClass().getName());
            IMLog2.LJIIJ(iMModuleTag2, StringBuilderCache.release(sb3), null);
            MangoContactSelectHelper.LJIIIIZZ(fragmentActivityLIZ, c570200MHv.LIZ);
            return;
        }
        InterfaceC570160MHr interfaceC570160MHr3 = this.LIZ;
        if (interfaceC570160MHr3 != null) {
            interfaceC570160MHr3.LIZIZ(this, "no realFlowContext");
        }
    }
}
