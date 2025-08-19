package X;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import bytedance.io.BdFileSystem;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.initializer.StorageManagerService;
import com.ss.android.ugc.aweme.services.AsyncAVService;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.external.ability.IAVUtilsService;
import com.ss.android.ugc.aweme.services.external.ability.IAbilityService;
import com.ss.android.ugc.aweme.services.external.ui.RecordConfig;
import com.ss.android.ugc.aweme.shortvideo.PublishNoLandingStack;
import com.ss.android.ugc.aweme.shortvideo.model.RecordPresetResource;
import com.ss.android.ugc.aweme.shortvideo.permission.CreativePermissionManager;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleToastFactory;
import com.ss.android.ugc.aweme.story.shootvideo.record.IMRecordLauncher$checkPermissionBeforeLaunch$1;
import com.ss.android.ugc.tools.utils.FileUtils;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0LAE, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C0LAE {
    public static final C0LAE LIZ = new C0LAE();
    public static Intent LIZIZ;

    public static void LIZIZ(final Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        IExternalService.Companion.ensureReady().asyncServiceWithActivity(context, "story", new IExternalService.ServiceLoadCallback() { // from class: X.0l1f
            @Override // com.ss.android.ugc.aweme.services.IExternalService.ServiceLoadCallback
            public final void onDismiss() {
                IExternalService.ServiceLoadCallback.DefaultImpls.onDismiss(this);
            }

            @Override // com.ss.android.ugc.aweme.services.IExternalService.ServiceLoadCallback
            public final void onFailed() {
                IExternalService.ServiceLoadCallback.DefaultImpls.onFailed(this);
            }

            @Override // com.ss.android.ugc.aweme.services.IExternalService.ServiceLoadCallback
            public final void onOK() {
                IExternalService.ServiceLoadCallback.DefaultImpls.onOK(this);
            }

            @Override // com.ss.android.ugc.aweme.services.IExternalService.ServiceLoadCallback
            public final void onLoad(AsyncAVService service, long j) {
                String stringExtra;
                Serializable serializableExtra;
                UrlModel urlModel;
                Serializable serializableExtra2;
                PublishNoLandingStack publishNoLandingStack;
                String stringExtra2;
                String stringExtra3;
                String stringExtra4;
                String stringExtra5;
                boolean booleanExtra;
                String stringExtra6;
                String stringExtra7;
                String stringExtra8;
                String stringExtra9;
                String stringExtra10;
                String stringExtra11;
                int intExtra;
                Intrinsics.checkNotNullParameter(service, "service");
                RecordConfig.Builder builder = new RecordConfig.Builder();
                Intent intent = C0LAE.LIZIZ;
                Boolean boolValueOf = null;
                if (intent != null) {
                    stringExtra = intent.getStringExtra("shoot_way");
                } else {
                    stringExtra = null;
                }
                builder.shootWay(stringExtra);
                builder.enterFrom("from_chat");
                builder.isSimpleMode(false);
                builder.translationType(3);
                Intent intent2 = C0LAE.LIZIZ;
                if (intent2 != null) {
                    serializableExtra = intent2.getSerializableExtra("send_to_user_head");
                } else {
                    serializableExtra = null;
                }
                if (serializableExtra instanceof UrlModel) {
                    urlModel = (UrlModel) serializableExtra;
                } else {
                    urlModel = null;
                }
                builder.chatUserHead(urlModel);
                Intent intent3 = C0LAE.LIZIZ;
                if (intent3 != null) {
                    serializableExtra2 = intent3.getSerializableExtra("extra_publish_no_landing_stack");
                } else {
                    serializableExtra2 = null;
                }
                if (serializableExtra2 instanceof PublishNoLandingStack) {
                    publishNoLandingStack = (PublishNoLandingStack) serializableExtra2;
                } else {
                    publishNoLandingStack = null;
                }
                builder.landingStack(publishNoLandingStack);
                Intent intent4 = C0LAE.LIZIZ;
                if (intent4 != null) {
                    stringExtra2 = intent4.getStringExtra("conversation_id");
                } else {
                    stringExtra2 = null;
                }
                builder.conversationId(stringExtra2);
                Intent intent5 = C0LAE.LIZIZ;
                if (intent5 != null) {
                    stringExtra3 = intent5.getStringExtra("conversation_show_name");
                } else {
                    stringExtra3 = null;
                }
                builder.conversationName(stringExtra3);
                Intent intent6 = C0LAE.LIZIZ;
                if (intent6 != null) {
                    stringExtra4 = intent6.getStringExtra("red_packet_open_msg_id");
                } else {
                    stringExtra4 = null;
                }
                builder.redPacketMsgID(stringExtra4);
                Intent intent7 = C0LAE.LIZIZ;
                if (intent7 != null) {
                    stringExtra5 = intent7.getStringExtra("enter_method");
                } else {
                    stringExtra5 = null;
                }
                builder.enterMethod(stringExtra5);
                Intent intent8 = C0LAE.LIZIZ;
                if (intent8 != null) {
                    booleanExtra = intent8.getBooleanExtra("extra_show_ai_text", false);
                } else {
                    booleanExtra = false;
                }
                builder.isShowAiTextByForce(booleanExtra);
                Intent intent9 = C0LAE.LIZIZ;
                if (intent9 != null) {
                    stringExtra6 = intent9.getStringExtra("to_user_id");
                } else {
                    stringExtra6 = null;
                }
                builder.imStoryToUserId(stringExtra6);
                Intent intent10 = C0LAE.LIZIZ;
                if (intent10 != null) {
                    stringExtra7 = intent10.getStringExtra("im_entrance");
                } else {
                    stringExtra7 = null;
                }
                builder.entrance(stringExtra7);
                Intent intent11 = C0LAE.LIZIZ;
                if (intent11 != null) {
                    stringExtra8 = intent11.getStringExtra("extra_sticker_id");
                } else {
                    stringExtra8 = null;
                }
                builder.sticker(stringExtra8);
                Intent intent12 = C0LAE.LIZIZ;
                if (intent12 != null) {
                    stringExtra9 = intent12.getStringExtra("extra_sticker_id");
                } else {
                    stringExtra9 = null;
                }
                builder.recordPresetResource(new RecordPresetResource(stringExtra9, null, null, null, null, null, null, null, null, null, null, null));
                Intent intent13 = C0LAE.LIZIZ;
                if (intent13 != null) {
                    boolValueOf = Boolean.valueOf(intent13.getBooleanExtra("no_show_daily", false));
                }
                builder.noShowDaily(boolValueOf);
                Intent intent14 = C0LAE.LIZIZ;
                if (intent14 != null && (intExtra = intent14.getIntExtra("extra_camera_facing", -1)) != -1) {
                    builder.cameraFacing(intExtra);
                }
                Intent intent15 = C0LAE.LIZIZ;
                if (intent15 != null && (stringExtra11 = intent15.getStringExtra("extra_music_id")) != null && stringExtra11.length() > 0) {
                    builder.musicId(stringExtra11);
                }
                Intent intent16 = C0LAE.LIZIZ;
                if (intent16 != null && (stringExtra10 = intent16.getStringExtra("custom_id")) != null && stringExtra10.length() > 0) {
                    builder.customPropId(stringExtra10);
                }
                service.uiService().recordService().startRecord(context, builder.build());
            }
        });
    }

    public static void LIZ(Context context, Intent intent) {
        boolean zLJIILL;
        IAbilityService iAbilityServiceAbilityService;
        IAVUtilsService iAVUtilsServiceAvUtilsService;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(intent, "intent");
        LIZIZ = intent;
        IExternalService.Companion companion = IExternalService.Companion;
        if (companion.ensureReady().publishService().isPublishing()) {
            CreativeStyleToastFactory.LIZJ(context.getApplicationContext(), C739390Ssg.LIZJ(R.string.__res_0x7f1105cc));
            return;
        }
        if (C2268221DjV.LIZ().LJIILLIIL().isRecording()) {
            CreativeStyleToastFactory.LIZJ(context.getApplicationContext(), C739390Ssg.LIZJ(R.string.__res_0x7f1132d6));
            return;
        }
        IExternalService orNull = companion.getOrNull();
        if (orNull != null && (iAbilityServiceAbilityService = orNull.abilityService()) != null && (iAVUtilsServiceAvUtilsService = iAbilityServiceAbilityService.avUtilsService()) != null) {
            zLJIILL = iAVUtilsServiceAvUtilsService.validSDWritableWithLogger("IM");
        } else {
            zLJIILL = FileUtils.LJIILL();
        }
        if (!zLJIILL) {
            CreativeStyleToastFactory.LIZIZ(R.string.__res_0x7f1177ce, context);
            return;
        }
        if (BdFileSystem.LJII(context) < 20971520) {
            if (context instanceof Activity) {
                StorageManagerService.LIZ().showStorageFullDialog((Activity) context);
            } else {
                StorageManagerService.LIZ().showStorageFullDialog();
            }
            CreativeStyleToastFactory.LIZIZ(R.string.__res_0x7f11253f, context);
            return;
        }
        new IMRecordLauncher$checkPermissionBeforeLaunch$1(LIZ);
        CreativePermissionManager.LJJIIJ();
        LIZIZ(context);
    }
}
