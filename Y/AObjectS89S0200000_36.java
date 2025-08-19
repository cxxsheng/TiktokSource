package Y;

import X.AbstractC1826340xW9;
import X.C0G0H;
import X.C0MA9;
import X.C0MAA;
import X.C1082410eAG;
import X.C1476405jT;
import X.C1749190vVi;
import X.C1846430y2Y;
import X.C1851230yAI;
import X.InterfaceC1826600xWZ;
import X.InterfaceC1851070yA2;
import android.content.Context;
import android.text.Editable;
import android.util.TypedValue;
import android.widget.EditText;
import androidx.fragment.app.Fragment;
import com.GlobalProxyLancet;
import com.bytedance.dux.button.DuxButton;
import com.bytedance.im.sugar.input.IMViewExtKt;
import com.bytedance.memoryx.StringBuilderCache;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.utils.KeyboardUtils;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.im.sdk.providedservices.IMInternalService;
import com.ss.android.ugc.aweme.im.sdk.relations.core.onlinelist.model.RecommendFriendsInfo;
import com.ss.android.ugc.aweme.im.sdk.relations.core.onlinelist.model.RecommendUserResponse;
import com.ss.android.ugc.aweme.im.sdk.share.panel.ShareEmojiPanelComponent;
import com.ss.android.ugc.aweme.im.service.model.IMContact;
import com.ss.android.ugc.aweme.im.service.model.IMConversation;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.im.service.service.IImShareService;
import com.ss.android.ugc.aweme.im.service.share.model.IncentiveFeedShareTask;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.im.share.api.abtest.IMShareUIBugfixExp;
import com.ss.android.ugc.aweme.im.share.postscriptpanel.IMSharePostscriptPanel;
import com.ss.android.ugc.aweme.im.share.postscriptpanel.IMSharePostscriptPanelV2;
import com.ss.android.ugc.aweme.im.share.utils.IMShareUtils;
import com.ss.android.ugc.aweme.profile.model.FollowStatus;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import com.ss.android.ugc.aweme.sticker.generic.AbstractGenericEffectView;
import com.ss.android.ugc.tools.view.widget.state.CommonUiState;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* loaded from: classes31.dex */
public class AObjectS89S0200000_36 implements Observer {
    public final int $t;
    public Object l0;
    public Object l1;

    @Override // androidx.lifecycle.Observer
    public final void onChanged(Object obj) {
        switch (this.$t) {
            case 0:
                onChanged$0(this, obj);
                break;
            case 1:
                onChanged$1(this, obj);
                break;
            case 2:
                onChanged$2(this, obj);
                break;
            case 3:
                onChanged$3(this, obj);
                break;
            case 4:
                onChanged$4(this, obj);
                break;
        }
    }

    public static final void onChanged$3(AObjectS89S0200000_36 aObjectS89S0200000_36, Object obj) {
        CommonUiState commonUiState = (CommonUiState) obj;
        if (commonUiState != null) {
            int i = C0MA9.LIZ[commonUiState.ordinal()];
            if (i != 1) {
                if (i != 2 && i != 3) {
                    return;
                }
                ((InterfaceC1826600xWZ) aObjectS89S0200000_36.l1).LIZ(false);
                return;
            }
            if (((AbstractGenericEffectView) aObjectS89S0200000_36.l0).F) {
                C1476405jT.LIZ.LIZ();
            }
            ((AbstractGenericEffectView) aObjectS89S0200000_36.l0).F = true;
            ((InterfaceC1826600xWZ) aObjectS89S0200000_36.l1).LIZ(true);
        }
    }

    public static final void onChanged$4(AObjectS89S0200000_36 aObjectS89S0200000_36, Object obj) {
        CommonUiState commonUiState = (CommonUiState) obj;
        if (commonUiState != null) {
            int i = C0MAA.LIZ[commonUiState.ordinal()];
            if (i != 1) {
                if (i != 2 && i != 3) {
                    return;
                }
                ((InterfaceC1826600xWZ) aObjectS89S0200000_36.l1).LIZ(false);
                return;
            }
            if (((AbstractC1826340xW9) aObjectS89S0200000_36.l0).H) {
                C1476405jT.LIZ.LIZ();
            }
            ((AbstractC1826340xW9) aObjectS89S0200000_36.l0).H = true;
            ((InterfaceC1826600xWZ) aObjectS89S0200000_36.l1).LIZ(true);
        }
    }

    public static final void onChanged$2(AObjectS89S0200000_36 aObjectS89S0200000_36, Object obj) {
        List<RecommendFriendsInfo> friends;
        IMUser iMUserLJIIJ;
        FollowStatus followStatus = (FollowStatus) obj;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("zyh ttt 关注变化状态监听");
        sb.append(followStatus.getUserId());
        sb.append(':');
        sb.append(followStatus.getFollowStatus());
        IMLog.LIZ(StringBuilderCache.release(sb));
        if (followStatus.getFollowStatus() != 2) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("zyh ttt1 关注变化状态监听");
            sb2.append(followStatus.getUserId());
            sb2.append(':');
            sb2.append(followStatus.getFollowStatus());
            IMLog.LIZ(StringBuilderCache.release(sb2));
            ((C1851230yAI) aObjectS89S0200000_36.l0).LIZIZ = true;
            RecommendUserResponse response = ((InterfaceC1851070yA2) aObjectS89S0200000_36.l1).getResponse();
            if (response != null && (friends = response.getFriends()) != null) {
                ArrayList arrayList = new ArrayList();
                for (Object obj2 : friends) {
                    if (Intrinsics.areEqual(((RecommendFriendsInfo) obj2).LJIILLIIL(false), followStatus.getUserId())) {
                        arrayList.add(obj2);
                    }
                }
                RecommendFriendsInfo recommendFriendsInfo = (RecommendFriendsInfo) CollectionsKt___CollectionsKt.firstOrNull((List) arrayList);
                if (recommendFriendsInfo != null && (iMUserLJIIJ = recommendFriendsInfo.LJIIJ("UserStatusChangeController-followStatusChangedListener")) != null) {
                    iMUserLJIIJ.setFollowStatus(followStatus.getFollowStatus());
                }
            }
        }
    }

    public static final void onChanged$0(AObjectS89S0200000_36 aObjectS89S0200000_36, Object obj) {
        DuxButton duxButton;
        String string;
        String string2;
        C1846430y2Y c1846430y2Y;
        SharePackage sharePackage;
        DuxButton duxButton2;
        SharePackage sharePackage2;
        Integer numValueOf;
        List<Long> friendWhiteList;
        String string3;
        Editable text;
        ShareEmojiPanelComponent shareEmojiPanelComponent;
        List<IMContact> list = (List) ((Pair) obj).getSecond();
        String str = ((IMSharePostscriptPanel) aObjectS89S0200000_36.l0).a;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("IMSharePostscriptPanel imContacts ");
        sb.append(list.size());
        CrashlyticsWrapper.log(str, StringBuilderCache.release(sb));
        DuxButton duxButton3 = ((IMSharePostscriptPanel) aObjectS89S0200000_36.l0).g;
        if (duxButton3 != null) {
            duxButton3.setVisibility(8);
        }
        DuxButton duxButton4 = ((IMSharePostscriptPanel) aObjectS89S0200000_36.l0).d;
        if (duxButton4 != null) {
            duxButton4.setVisibility(0);
        }
        int size = list.size();
        if (((IMSharePostscriptPanel) aObjectS89S0200000_36.l0).getEnableBigEmoji() && (shareEmojiPanelComponent = ((IMSharePostscriptPanel) aObjectS89S0200000_36.l0).j) != null) {
            shareEmojiPanelComponent.LIZIZ(size);
        }
        Boolean boolValueOf = null;
        if (size <= 0) {
            EditText editText = ((IMSharePostscriptPanel) aObjectS89S0200000_36.l0).e;
            if (editText != null && (text = editText.getText()) != null) {
                text.clear();
            }
            KeyboardUtils.dismissKeyboard(((IMSharePostscriptPanel) aObjectS89S0200000_36.l0).e);
        } else if (size > 1) {
            if (size > 10 || ((c1846430y2Y = ((IMSharePostscriptPanel) aObjectS89S0200000_36.l0).b) != null && !c1846430y2Y.LJ)) {
                DuxButton duxButton5 = ((IMSharePostscriptPanel) aObjectS89S0200000_36.l0).f;
                if (duxButton5 != null) {
                    duxButton5.setVisibility(8);
                }
            } else {
                for (IMContact iMContact : list) {
                    if (iMContact instanceof IMConversation) {
                        String str2 = ((IMSharePostscriptPanel) aObjectS89S0200000_36.l0).a;
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("当前联系人是群聊联系人 ");
                        sb2.append(iMContact.getDisplayName());
                        CrashlyticsWrapper.log(str2, StringBuilderCache.release(sb2));
                    } else if (PlatformAbility.LIZIZ.getShare().isFlowContact(iMContact)) {
                        String str3 = ((IMSharePostscriptPanel) aObjectS89S0200000_36.l0).a;
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append("当前联系人是豆包 ");
                        sb3.append(iMContact.getDisplayName());
                        CrashlyticsWrapper.log(str3, StringBuilderCache.release(sb3));
                    }
                    DuxButton duxButton6 = ((IMSharePostscriptPanel) aObjectS89S0200000_36.l0).f;
                    if (duxButton6 != null) {
                        duxButton6.setVisibility(8);
                    }
                }
                DuxButton duxButton7 = ((IMSharePostscriptPanel) aObjectS89S0200000_36.l0).f;
                if (duxButton7 != null) {
                    duxButton7.setVisibility(0);
                }
                if (IMShareUIBugfixExp.LIZ() && (duxButton2 = ((IMSharePostscriptPanel) aObjectS89S0200000_36.l0).d) != null) {
                    IMViewExtKt.LIZJ(duxButton2, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 8, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
                }
                C1846430y2Y c1846430y2Y2 = ((IMSharePostscriptPanel) aObjectS89S0200000_36.l0).b;
                if (c1846430y2Y2 != null) {
                    sharePackage = c1846430y2Y2.LIZJ;
                } else {
                    sharePackage = null;
                }
                IMShareUtils.LJII(sharePackage, "btn_show");
            }
            DuxButton duxButton8 = ((IMSharePostscriptPanel) aObjectS89S0200000_36.l0).d;
            if (duxButton8 != null) {
                Context context = ((Fragment) aObjectS89S0200000_36.l1).getContext();
                if (context != null) {
                    string2 = context.getString(R.string.__res_0x7f114950);
                } else {
                    string2 = null;
                }
                duxButton8.setText(string2);
            }
        } else {
            DuxButton duxButton9 = ((IMSharePostscriptPanel) aObjectS89S0200000_36.l0).d;
            if (duxButton9 != null) {
                Context context2 = ((Fragment) aObjectS89S0200000_36.l1).getContext();
                if (context2 != null) {
                    string = context2.getString(R.string.__res_0x7f114952);
                } else {
                    string = null;
                }
                duxButton9.setText(string);
            }
            DuxButton duxButton10 = ((IMSharePostscriptPanel) aObjectS89S0200000_36.l0).f;
            if (duxButton10 != null) {
                duxButton10.setVisibility(8);
            }
            if (IMShareUIBugfixExp.LIZ() && (duxButton = ((IMSharePostscriptPanel) aObjectS89S0200000_36.l0).d) != null) {
                IMViewExtKt.LIZJ(duxButton, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 16, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
            }
        }
        IMSharePostscriptPanel iMSharePostscriptPanel = (IMSharePostscriptPanel) aObjectS89S0200000_36.l0;
        iMSharePostscriptPanel.getClass();
        C1082410eAG c1082410eAG = IncentiveFeedShareTask.Companion;
        C1846430y2Y c1846430y2Y3 = iMSharePostscriptPanel.b;
        if (c1846430y2Y3 != null) {
            sharePackage2 = c1846430y2Y3.LIZJ;
        } else {
            sharePackage2 = null;
        }
        c1082410eAG.getClass();
        IncentiveFeedShareTask incentiveFeedShareTaskLIZ = C1082410eAG.LIZ(sharePackage2);
        if (incentiveFeedShareTaskLIZ != null && (friendWhiteList = incentiveFeedShareTaskLIZ.getFriendWhiteList()) != null) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                if (!friendWhiteList.contains(Long.valueOf(C0G0H.LIZIZ(C1749190vVi.LIZIZ(it.next()))))) {
                    numValueOf = null;
                    break;
                }
            }
            numValueOf = Integer.valueOf(R.drawable.__res_0x7f08598e);
            DuxButton duxButton11 = ((IMSharePostscriptPanel) aObjectS89S0200000_36.l0).d;
            if (duxButton11 != null) {
                Context context3 = ((Fragment) aObjectS89S0200000_36.l1).getContext();
                if (context3 != null) {
                    string3 = context3.getString(R.string.__res_0x7f114a7e);
                } else {
                    string3 = null;
                }
                duxButton11.setText(string3);
            }
        } else {
            numValueOf = null;
            break;
        }
        IImShareService shareService = IMInternalService.createIIMInternalServicebyMonsterPlugin(false).getShareService();
        IMSharePostscriptPanel iMSharePostscriptPanel2 = (IMSharePostscriptPanel) aObjectS89S0200000_36.l0;
        DuxButton duxButton12 = iMSharePostscriptPanel2.d;
        C1846430y2Y c1846430y2Y4 = iMSharePostscriptPanel2.b;
        if (c1846430y2Y4 != null) {
            boolValueOf = Boolean.valueOf(c1846430y2Y4.LJIILLIIL);
        }
        shareService.LJLLI(duxButton12, true, boolValueOf, numValueOf);
    }

    public static final void onChanged$1(AObjectS89S0200000_36 aObjectS89S0200000_36, Object obj) {
        DuxButton duxButton;
        String string;
        String string2;
        C1846430y2Y c1846430y2Y;
        SharePackage sharePackage;
        DuxButton duxButton2;
        SharePackage sharePackage2;
        Integer numValueOf;
        List<Long> friendWhiteList;
        String string3;
        Editable text;
        ShareEmojiPanelComponent shareEmojiPanelComponent;
        List<IMContact> list = (List) ((Pair) obj).getSecond();
        String str = ((IMSharePostscriptPanelV2) aObjectS89S0200000_36.l0).a;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("IMSharePostscriptPanel imContacts ");
        sb.append(list.size());
        CrashlyticsWrapper.log(str, StringBuilderCache.release(sb));
        DuxButton duxButton3 = ((IMSharePostscriptPanelV2) aObjectS89S0200000_36.l0).g;
        if (duxButton3 != null) {
            duxButton3.setVisibility(8);
        }
        DuxButton duxButton4 = ((IMSharePostscriptPanelV2) aObjectS89S0200000_36.l0).d;
        if (duxButton4 != null) {
            duxButton4.setVisibility(0);
        }
        int size = list.size();
        if (((IMSharePostscriptPanelV2) aObjectS89S0200000_36.l0).getEnableBigEmoji() && (shareEmojiPanelComponent = ((IMSharePostscriptPanelV2) aObjectS89S0200000_36.l0).j) != null) {
            shareEmojiPanelComponent.LIZIZ(size);
        }
        Boolean boolValueOf = null;
        if (size <= 0) {
            EditText editText = ((IMSharePostscriptPanelV2) aObjectS89S0200000_36.l0).e;
            if (editText != null && (text = editText.getText()) != null) {
                text.clear();
            }
            KeyboardUtils.dismissKeyboard(((IMSharePostscriptPanelV2) aObjectS89S0200000_36.l0).e);
        } else if (size > 1) {
            if (size > 10 || ((c1846430y2Y = ((IMSharePostscriptPanelV2) aObjectS89S0200000_36.l0).b) != null && !c1846430y2Y.LJ)) {
                DuxButton duxButton5 = ((IMSharePostscriptPanelV2) aObjectS89S0200000_36.l0).f;
                if (duxButton5 != null) {
                    duxButton5.setVisibility(8);
                }
            } else {
                for (IMContact iMContact : list) {
                    if (iMContact instanceof IMConversation) {
                        String str2 = ((IMSharePostscriptPanelV2) aObjectS89S0200000_36.l0).a;
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("当前联系人是群聊联系人 ");
                        sb2.append(iMContact.getDisplayName());
                        CrashlyticsWrapper.log(str2, StringBuilderCache.release(sb2));
                    } else if (PlatformAbility.LIZIZ.getShare().isFlowContact(iMContact)) {
                        String str3 = ((IMSharePostscriptPanelV2) aObjectS89S0200000_36.l0).a;
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append("当前联系人是豆包 ");
                        sb3.append(iMContact.getDisplayName());
                        CrashlyticsWrapper.log(str3, StringBuilderCache.release(sb3));
                    }
                    DuxButton duxButton6 = ((IMSharePostscriptPanelV2) aObjectS89S0200000_36.l0).f;
                    if (duxButton6 != null) {
                        duxButton6.setVisibility(8);
                    }
                }
                DuxButton duxButton7 = ((IMSharePostscriptPanelV2) aObjectS89S0200000_36.l0).f;
                if (duxButton7 != null) {
                    duxButton7.setVisibility(0);
                }
                if (IMShareUIBugfixExp.LIZ() && (duxButton2 = ((IMSharePostscriptPanelV2) aObjectS89S0200000_36.l0).d) != null) {
                    IMViewExtKt.LIZJ(duxButton2, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 8, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
                }
                C1846430y2Y c1846430y2Y2 = ((IMSharePostscriptPanelV2) aObjectS89S0200000_36.l0).b;
                if (c1846430y2Y2 != null) {
                    sharePackage = c1846430y2Y2.LIZJ;
                } else {
                    sharePackage = null;
                }
                IMShareUtils.LJII(sharePackage, "btn_show");
            }
            DuxButton duxButton8 = ((IMSharePostscriptPanelV2) aObjectS89S0200000_36.l0).d;
            if (duxButton8 != null) {
                Context context = ((Fragment) aObjectS89S0200000_36.l1).getContext();
                if (context != null) {
                    string2 = context.getString(R.string.__res_0x7f114950);
                } else {
                    string2 = null;
                }
                duxButton8.setText(string2);
            }
        } else {
            DuxButton duxButton9 = ((IMSharePostscriptPanelV2) aObjectS89S0200000_36.l0).d;
            if (duxButton9 != null) {
                Context context2 = ((Fragment) aObjectS89S0200000_36.l1).getContext();
                if (context2 != null) {
                    string = context2.getString(R.string.__res_0x7f114952);
                } else {
                    string = null;
                }
                duxButton9.setText(string);
            }
            DuxButton duxButton10 = ((IMSharePostscriptPanelV2) aObjectS89S0200000_36.l0).f;
            if (duxButton10 != null) {
                duxButton10.setVisibility(8);
            }
            if (IMShareUIBugfixExp.LIZ() && (duxButton = ((IMSharePostscriptPanelV2) aObjectS89S0200000_36.l0).d) != null) {
                IMViewExtKt.LIZJ(duxButton, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 16, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
            }
        }
        IMSharePostscriptPanelV2 iMSharePostscriptPanelV2 = (IMSharePostscriptPanelV2) aObjectS89S0200000_36.l0;
        iMSharePostscriptPanelV2.getClass();
        C1082410eAG c1082410eAG = IncentiveFeedShareTask.Companion;
        C1846430y2Y c1846430y2Y3 = iMSharePostscriptPanelV2.b;
        if (c1846430y2Y3 != null) {
            sharePackage2 = c1846430y2Y3.LIZJ;
        } else {
            sharePackage2 = null;
        }
        c1082410eAG.getClass();
        IncentiveFeedShareTask incentiveFeedShareTaskLIZ = C1082410eAG.LIZ(sharePackage2);
        if (incentiveFeedShareTaskLIZ != null && (friendWhiteList = incentiveFeedShareTaskLIZ.getFriendWhiteList()) != null) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                if (!friendWhiteList.contains(Long.valueOf(C0G0H.LIZIZ(C1749190vVi.LIZIZ(it.next()))))) {
                    numValueOf = null;
                    break;
                }
            }
            numValueOf = Integer.valueOf(R.drawable.__res_0x7f08598e);
            DuxButton duxButton11 = ((IMSharePostscriptPanelV2) aObjectS89S0200000_36.l0).d;
            if (duxButton11 != null) {
                Context context3 = ((Fragment) aObjectS89S0200000_36.l1).getContext();
                if (context3 != null) {
                    string3 = context3.getString(R.string.__res_0x7f114a7e);
                } else {
                    string3 = null;
                }
                duxButton11.setText(string3);
            }
        } else {
            numValueOf = null;
            break;
        }
        IImShareService shareService = IMInternalService.createIIMInternalServicebyMonsterPlugin(false).getShareService();
        IMSharePostscriptPanelV2 iMSharePostscriptPanelV22 = (IMSharePostscriptPanelV2) aObjectS89S0200000_36.l0;
        DuxButton duxButton12 = iMSharePostscriptPanelV22.d;
        C1846430y2Y c1846430y2Y4 = iMSharePostscriptPanelV22.b;
        if (c1846430y2Y4 != null) {
            boolValueOf = Boolean.valueOf(c1846430y2Y4.LJIILLIIL);
        }
        shareService.LJLLI(duxButton12, true, boolValueOf, numValueOf);
    }

    public AObjectS89S0200000_36(Object obj, Object obj2, int i) {
        this.$t = i;
        this.l0 = obj;
        this.l1 = obj2;
    }
}
