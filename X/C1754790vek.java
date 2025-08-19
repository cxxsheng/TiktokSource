package X;

import Y.ACListenerS109S0300000_36;
import Y.AObjectS339S0200000_34;
import Y.AObjectS5S1110000_34;
import Y.AObjectS5S3100000_34;
import Y.AObjectS99S1100000_13;
import Y.ARunnableS341S0100000_2;
import android.content.Context;
import android.content.DialogInterface;
import android.content.res.Resources;
import android.widget.ListView;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.im.core.client.callback.IRequestListener;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.IMError;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.common.ui.AlertDialogHelper;
import com.ss.android.ugc.aweme.experiment.LiveAudienceAvatarConfig;
import com.ss.android.ugc.aweme.im.sdk.abtest.ABImStrangerBlockOptimize;
import com.ss.android.ugc.aweme.im.sdk.abtest.StrangerCellClickFixSetting;
import com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt;
import com.ss.android.ugc.aweme.im.sdk.core.SecUidOfIMUserManager;
import com.ss.android.ugc.aweme.im.sdk.core.UserRequestParam;
import com.ss.android.ugc.aweme.im.sdk.module.session.session.ChatSession;
import com.ss.android.ugc.aweme.im.sdk.utils.report.ImAbNewReportV2Experiment;
import com.ss.android.ugc.aweme.im.sdk.utils.report.ImAbNewReportV3Experiment;
import com.ss.android.ugc.aweme.im.sdk.utils.report.biz.EnterPersonalDetailEvent;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.im.service.session.IAction;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.0vek, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public class C1754790vek extends ChatSession {

    @SerializedName("stranger_tag")
    public String D;

    @SerializedName("tag_status")
    public int E;

    @SerializedName("location")
    public String F;

    @SerializedName("age")
    public int G;

    @SerializedName("toast_value")
    public int H;

    @SerializedName("gender")
    public int I;

    /* renamed from: J, reason: collision with root package name */
    @SerializedName("item_list")
    public List<Object> f3732J;

    public static String LJLLL(int i) {
        switch (i) {
            case 0:
                return "通讯录好友";
            case 1:
                return "共同好友";
            case 2:
                return "粉丝团等级";
            case 3:
                return "关注天数";
            case 4:
                return "作品信息";
            case 5:
            default:
                return "";
            case 6:
                return "铁粉";
            case 7:
                return "消费次数";
            case 8:
                return "直播会员";
            case 9:
                return "电商会员";
        }
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.module.session.session.ChatSession, X.AbstractC1859050yMu
    public int LJJ() {
        return 1;
    }

    public final String LJLZ() {
        return this.D;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.module.session.session.ChatSession, X.AbstractC1859050yMu
    public IAction LIZ() {
        return new IAction() { // from class: X.0vem
            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Type inference failed for: r2v1, types: [X.0vda, X.0veu] */
            @Override // com.ss.android.ugc.aweme.im.service.session.IAction
            public final void LIZ(final Context context, final AbstractC1859050yMu abstractC1859050yMu, int i, int i2, Map map) {
                final C1754790vek c1754790vek = this.LIZ;
                c1754790vek.getClass();
                if (i == 1) {
                    ?? r2 = new InterfaceC1754890veu() { // from class: X.0vda
                        /* JADX WARN: Removed duplicated region for block: B:23:0x00a3  */
                        @Override // X.InterfaceC1754890veu
                        /*
                            Code decompiled incorrectly, please refer to instructions dump.
                            To view partially-correct add '--show-bad-code' argument
                        */
                        public final void LIZ(com.ss.android.ugc.aweme.im.service.model.IMUser r10) throws org.json.JSONException {
                            /*
                                Method dump skipped, instructions count: 327
                                To view this dump add '--comments-level debug' option
                            */
                            throw new UnsupportedOperationException("Method not decompiled: X.C1754070vda.LIZ(com.ss.android.ugc.aweme.im.service.model.IMUser):void");
                        }
                    };
                    if (((Boolean) StrangerCellClickFixSetting.LIZ.getValue()).booleanValue()) {
                        c1754790vek.LJJLL(UserRequestParam.Scene.CACHE_DB_NET, Boolean.FALSE, r2);
                    } else {
                        c1754790vek.LJJZ(r2);
                    }
                    C1754620veT.LIZ(c1754790vek.v).LJIJI("key_strange_tag_show_times", "2");
                    return;
                }
                if (i == 2) {
                    c1754790vek.LJLLJ("click_head");
                    return;
                }
                if (i == 0) {
                    ABImStrangerBlockOptimize.LIZ.getClass();
                    if (ABImStrangerBlockOptimize.LIZ()) {
                        c1754790vek.LJJZ(new InterfaceC1754890veu() { // from class: X.0ven
                            @Override // X.InterfaceC1754890veu
                            public final void LIZ(IMUser iMUser) {
                                int i3;
                                final C1754790vek c1754790vek2 = c1754790vek;
                                final Context context2 = context;
                                AbstractC1859050yMu abstractC1859050yMu2 = abstractC1859050yMu;
                                c1754790vek2.getClass();
                                final String strLJIIZILJ = abstractC1859050yMu2.LJIIZILJ();
                                if (iMUser != null) {
                                    boolean zIsBlock = iMUser.isBlock();
                                    C1866560yZ1 c1866560yZ1 = C1866560yZ1.LIZ;
                                    if (zIsBlock) {
                                        i3 = R.string.__res_0x7f114c55;
                                    } else {
                                        i3 = R.string.__res_0x7f113bbf;
                                    }
                                    String string = context2.getString(i3);
                                    AObjectS5S1110000_34 aObjectS5S1110000_34 = new AObjectS5S1110000_34(iMUser, strLJIIZILJ, zIsBlock, 1);
                                    c1866560yZ1.getClass();
                                    C1866560yZ1.LIZ(R.drawable.__res_0x7f082851, string, false, aObjectS5S1110000_34);
                                    C1866560yZ1.LIZ(R.drawable.__res_0x7f082857, context2.getString(R.string.__res_0x7f11489e), false, new AObjectS99S1100000_13(iMUser, strLJIIZILJ, 1));
                                    C1866560yZ1.LIZ(R.drawable.__res_0x7f082852, context2.getString(R.string.__res_0x7f113e4e), true, new Function0() { // from class: X.0ver
                                        @Override // kotlin.jvm.functions.Function0
                                        public final Object invoke() {
                                            C1754790vek c1754790vek3 = c1754790vek2;
                                            String str = strLJIIZILJ;
                                            Context context3 = context2;
                                            c1754790vek3.getClass();
                                            C1859610yNo.LIZJ(new C1859620yNp("chat_delete_click", "long_press", "inner_message", str, "陌生人消息", "stranger_message", "", true, false, false, null));
                                            C1754790vek.LJLLILLLL(context3, str);
                                            return null;
                                        }
                                    });
                                    C1866560yZ1.LJI(ActivityStack.getTopActivity());
                                }
                            }
                        });
                        return;
                    } else if (C175800fB.LIZ == 1) {
                        c1754790vek.LJJZ(new InterfaceC1754890veu() { // from class: X.0vel
                            @Override // X.InterfaceC1754890veu
                            public final void LIZ(final IMUser iMUser) {
                                int i3;
                                final C1754790vek c1754790vek2 = c1754790vek;
                                final Context context2 = context;
                                AbstractC1859050yMu abstractC1859050yMu2 = abstractC1859050yMu;
                                c1754790vek2.getClass();
                                final String strLJIIZILJ = abstractC1859050yMu2.LJIIZILJ();
                                if (iMUser != null) {
                                    final boolean zIsBlock = iMUser.isBlock();
                                    AlertDialogHelper alertDialogHelper = new AlertDialogHelper(context2);
                                    ArrayList arrayList = new ArrayList();
                                    Resources resources = context2.getResources();
                                    if (zIsBlock) {
                                        i3 = R.string.__res_0x7f114c55;
                                    } else {
                                        i3 = R.string.__res_0x7f113bbf;
                                    }
                                    arrayList.add(resources.getString(i3));
                                    arrayList.add(context2.getResources().getString(R.string.__res_0x7f11489e));
                                    arrayList.add(context2.getResources().getString(R.string.__res_0x7f113e57));
                                    alertDialogHelper.setItems((CharSequence[]) arrayList.toArray(new String[3]), new DialogInterface.OnClickListener() { // from class: X.0vep
                                        @Override // android.content.DialogInterface.OnClickListener
                                        public final void onClick(DialogInterface dialogInterface, int i4) {
                                            C1754790vek c1754790vek3 = c1754790vek2;
                                            boolean z = zIsBlock;
                                            String str = strLJIIZILJ;
                                            IMUser iMUser2 = iMUser;
                                            Context context3 = context2;
                                            c1754790vek3.getClass();
                                            if (i4 == 0) {
                                                dialogInterface.dismiss();
                                                StringBuilder sb = new StringBuilder();
                                                if (z) {
                                                    sb.append("aweme://im/conversation_unblock?");
                                                } else {
                                                    sb.append("aweme://im/conversation_block?");
                                                }
                                                sb.append("conversation_id=");
                                                sb.append(str);
                                                sb.append("&user_id=");
                                                sb.append(iMUser2.getUid());
                                                sb.append("&show_report=1&enter_from=stranger_message&enter_method=long_press");
                                                C1726060uuP.LIZJ(sb.toString(), "top_window", "smart_router");
                                                return;
                                            }
                                            if (i4 == 1) {
                                                dialogInterface.dismiss();
                                                C572820MRx.LIZ("stranger_message", "long_press", false);
                                                ConversationExtKt.LLJJJJLIIL(C1723450uqC.LIZ().LJII(str), C1740710vI2.LJ(), iMUser2, iMUser2.getReportUniqueId(), 1, null, "stranger_message_long_press", null);
                                            } else {
                                                if (i4 != 2) {
                                                    return;
                                                }
                                                dialogInterface.dismiss();
                                                C1859610yNo.LIZJ(new C1859620yNp("chat_delete_click", "long_press", "inner_message", str, "陌生人消息", "stranger_message", "", true, false, false, null));
                                                C1754790vek.LJLLILLLL(context3, str);
                                            }
                                        }
                                    });
                                    c1754790vek2.LJLIIIL();
                                    ListView listView = alertDialogHelper.show().getListView();
                                    TimonTransmit.android_view_View_post(listView, new ARunnableS341S0100000_2(listView, 1));
                                }
                            }
                        });
                        return;
                    } else {
                        c1754790vek.LLFF(context, abstractC1859050yMu);
                        return;
                    }
                }
                if (i == 5) {
                    C1754740vef c1754740vef = C1754740vef.LIZ;
                    AObjectS339S0200000_34 aObjectS339S0200000_34 = new AObjectS339S0200000_34(abstractC1859050yMu, c1754790vek, 1);
                    c1754740vef.getClass();
                    C1754740vef.LIZLLL(context, null, null, 8, aObjectS339S0200000_34);
                    return;
                }
                if (i == 6) {
                    c1754790vek.LJLLJ("click_video_cover");
                } else if (i == 7) {
                    c1754790vek.LLFF(context, abstractC1859050yMu);
                } else {
                    if (i != 10) {
                        return;
                    }
                    c1754790vek.LJLLJ("click_name");
                }
            }
        };
    }

    public final Conversation LJLLLLLL() {
        return C1723450uqC.LIZ().LJII(this.v);
    }

    @Override // X.AbstractC1859050yMu
    public String LJIIIZ() {
        IMUser iMUserLJJLJLI = LJJLJLI("StrangerSession");
        if (iMUserLJJLJLI != null) {
            return iMUserLJJLJLI.getDisplayName();
        }
        IMLog.e("StrangerSession", "getName user invalid");
        return "";
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(super.toString());
        sb.append("location: ");
        sb.append(this.F);
        sb.append(": age: ");
        sb.append(this.G);
        sb.append(" itemList: ");
        sb.append(this.f3732J.toString());
        return StringBuilderCache.release(sb);
    }

    public final void LJZ(int i) {
        this.G = i;
    }

    public final void LJZI(int i) {
        this.I = i;
    }

    public final void LJZL(List<Object> list) {
        this.f3732J = list;
    }

    public final void LL(String str) {
        this.F = str;
    }

    public final void LLD(String str) {
        this.D = str;
    }

    public final void LLF(int i) {
        this.H = i;
    }

    public C1754790vek(String str) {
        super(str);
        this.E = 5;
        this.f3732J = new LinkedList();
    }

    public static String LJLLLL(C1754790vek c1754790vek) {
        int i;
        if (c1754790vek.G != 0) {
            i = 1;
        } else {
            i = 0;
        }
        if (c1754790vek.I != 0) {
            i |= 2;
        }
        if (c1754790vek.F != null) {
            i |= 4;
        }
        switch (i) {
            case 1:
                return "年龄";
            case 2:
                return "性别";
            case 3:
                return "性别+年龄";
            case 4:
                return "城市";
            case 5:
                return "城市+年龄";
            case 6:
                return "城市+性别";
            case 7:
                return "城市+性别+年龄";
            default:
                return "";
        }
    }

    public final void LJLLJ(String str) {
        long jLJ = C1754620veT.LJ(this.v);
        SecUidOfIMUserManager.LJFF(String.valueOf(jLJ));
        if (ImAbNewReportV3Experiment.LIZ()) {
            C1748700vUv.LIZ.LIZJ(String.valueOf(jLJ), LJJLJ(), "message_stranger", str);
        } else {
            C1748700vUv.LIZ.LIZJ(String.valueOf(jLJ), LJJLJ(), "stranger_message", str);
        }
        if (ImAbNewReportV2Experiment.LIZ()) {
            EnterPersonalDetailEvent enterPersonalDetailEvent = new EnterPersonalDetailEvent(String.valueOf(jLJ));
            String cid = this.v;
            Intrinsics.checkNotNullParameter(cid, "cid");
            C1711890uXY c1711890uXYLJFF = C1754270vdu.LIZIZ().LJFF(cid);
            c1711890uXYLJFF.LIZLLL = false;
            enterPersonalDetailEvent.LJ(c1711890uXYLJFF);
            enterPersonalDetailEvent.LIZIZ = "message_stranger";
            enterPersonalDetailEvent.LIZJ = "click_cell_head";
            enterPersonalDetailEvent.report();
            return;
        }
        new C1854550yFe().LJIILIIL(String.valueOf(jLJ), "stranger_message", str);
    }

    public static void LJLLILLLL(Context context, String str) {
        String str2 = C1848800y6N.LIZ;
        C1848800y6N.LJIIL(str);
        C1754740vef c1754740vef = C1754740vef.LIZ;
        AObjectS5S3100000_34 aObjectS5S3100000_34 = new AObjectS5S3100000_34(context, str, 0);
        c1754740vef.getClass();
        C1754740vef.LIZLLL(context, "stranger_message", "long_press", 8, aObjectS5S3100000_34);
        HashMap map = new HashMap();
        map.put("delete_status", LiveAudienceAvatarConfig.DEFAULT);
        map.put("show_rank", ProfileManager.VERSION);
        C1754740vef.LJI(str, map);
    }

    public final void LJLLI(AbstractC1859050yMu abstractC1859050yMu, String str) {
        ChatSession.LJLI(str, abstractC1859050yMu.LJIIZILJ());
        C1723450uqC.LIZ().LIZLLL(this.v, new IRequestListener<String>() { // from class: X.0KHQ
            @Override // com.bytedance.im.core.client.callback.IRequestListener
            public final void onFailure(IMError iMError) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("delete failed: ");
                sb.append(iMError);
                IMLog.i("StrangerSession", StringBuilderCache.release(sb));
            }

            @Override // com.bytedance.im.core.client.callback.IRequestListener
            public final void onSuccess(String str2) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("delete success: ");
                sb.append(str2);
                IMLog.i("StrangerSession", StringBuilderCache.release(sb));
            }
        });
        new C1854550yFe();
        C1854550yFe.LJIIIIZZ(abstractC1859050yMu.LJIIZILJ());
    }

    public final void LLFF(Context context, AbstractC1859050yMu abstractC1859050yMu) {
        AlertDialogHelper alertDialogHelper = new AlertDialogHelper(context);
        ArrayList arrayList = new ArrayList();
        arrayList.add(context.getResources().getString(R.string.__res_0x7f113e57));
        alertDialogHelper.setItems((CharSequence[]) arrayList.toArray(new String[1]), new ACListenerS109S0300000_36(context, this, abstractC1859050yMu, 2));
        LJLIIIL();
        ListView listView = alertDialogHelper.show().getListView();
        TimonTransmit.android_view_View_post(listView, new ARunnableS341S0100000_2(listView, 1));
    }
}
