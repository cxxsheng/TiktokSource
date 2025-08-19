package X;

import android.app.Dialog;
import android.os.Bundle;
import android.view.ViewGroup;
import androidx.fragment.app.DialogFragment;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.im.IMProxy;
import com.ss.android.ugc.aweme.im.service.model.IMContact;
import com.ss.android.ugc.aweme.im.service.service.IImShareServiceKt;
import com.ss.android.ugc.aweme.im.service.share.callback.IImShareCallback;
import com.ss.android.ugc.aweme.im.share.api.sharelist.IMShareContactType;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QPresenter;
import com.ss.android.ugc.aweme.sharefeed.mob.AwemeShareMobHelper;
import com.ss.android.ugc.aweme.shareplatform.root.SharePanelModel;
import com.ss.android.ugc.aweme.shareplatform.social.SocialCoreModel;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import com.ss.android.ugc.aweme.sharer.ui.utils.ExtraKey;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0eAI, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1082430eAI extends QPresenter {
    public final C1086920eHX a;
    public InterfaceC1082490eAO b;

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public final void onUnBind() {
        super.onUnBind();
        InterfaceC1082490eAO interfaceC1082490eAO = this.b;
        if (interfaceC1082490eAO != null) {
            interfaceC1082490eAO.onDestroy();
        }
    }

    public C1082430eAI(C1086920eHX config) {
        Intrinsics.checkNotNullParameter(config, "config");
        this.a = config;
    }

    public final void T(String str) {
        String string;
        Aweme awemeLIZIZ;
        SharePackage sharePackageLJJ;
        SharePackage sharePackageLJJ2;
        SharePackage sharePackageLJJ3;
        Bundle extras;
        SocialCoreModel socialCoreModel = this.a.LJIJ;
        Map<String, String> mapLIZLLL = null;
        if (socialCoreModel != null && (sharePackageLJJ3 = socialCoreModel.LJJ()) != null && (extras = sharePackageLJJ3.getExtras()) != null) {
            string = extras.getString(ExtraKey.enterFrom.getValue(), "");
        } else {
            string = null;
        }
        SocialCoreModel socialCoreModel2 = this.a.LJIJ;
        if (socialCoreModel2 != null) {
            awemeLIZIZ = C1081400e8d.LIZIZ(socialCoreModel2);
        } else {
            awemeLIZIZ = null;
        }
        if (Intrinsics.areEqual(str, "show")) {
            SocialCoreModel socialCoreModel3 = this.a.LJIJ;
            if (socialCoreModel3 != null && (sharePackageLJJ2 = socialCoreModel3.LJJ()) != null) {
                mapLIZLLL = IImShareServiceKt.LIZLLL(sharePackageLJJ2);
            }
            AwemeShareMobHelper.LJ(awemeLIZIZ, string, "friend", mapLIZLLL, true);
            return;
        }
        if (!Intrinsics.areEqual(str, "click")) {
            return;
        }
        SocialCoreModel socialCoreModel4 = this.a.LJIJ;
        if (socialCoreModel4 != null && (sharePackageLJJ = socialCoreModel4.LJJ()) != null) {
            mapLIZLLL = IImShareServiceKt.LIZLLL(sharePackageLJJ);
        }
        AwemeShareMobHelper.LIZLLL(awemeLIZIZ, string, "friend", mapLIZLLL, true);
    }

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public final void onBind(final QModel qModel) {
        final AbstractC1082920eB5 abstractC1082920eB5;
        DialogFragment dialogFragment;
        C1082910eB4 c1082910eB4;
        if (!(qModel instanceof SharePanelModel)) {
            return;
        }
        C1069070dok c1069070dok = (C1069070dok) qModel;
        if (!(((LinkedHashMap) c1069070dok.j).get(this) instanceof C1081090e88)) {
            return;
        }
        AbstractC1069060doj abstractC1069060doj = c1069070dok.l;
        String strLJ = null;
        if (abstractC1069060doj instanceof AbstractC1082920eB5) {
            abstractC1082920eB5 = (AbstractC1082920eB5) abstractC1069060doj;
        } else {
            abstractC1082920eB5 = null;
        }
        C1082440eAJ c1082440eAJ = new C1082440eAJ();
        c1082440eAJ.LIZ = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id.ggv);
        AbstractC1069060doj abstractC1069060doj2 = c1069070dok.l;
        if (abstractC1069060doj2 != null) {
            dialogFragment = abstractC1069060doj2.LIZLLL;
        } else {
            dialogFragment = null;
        }
        c1082440eAJ.LIZIZ = dialogFragment;
        C1086920eHX c1086920eHX = this.a;
        c1082440eAJ.LIZJ = c1086920eHX.LJI;
        c1082440eAJ.LIZLLL = c1086920eHX.LJFF;
        c1082440eAJ.LJFF = true;
        c1082440eAJ.LJI = c1069070dok.c;
        c1082440eAJ.LJIIJ = c1086920eHX.LJIILJJIL;
        c1082440eAJ.LJIIJJI = c1086920eHX.LJIILL;
        c1082440eAJ.LJIIL = c1086920eHX.LJIJJ;
        c1082440eAJ.LJIILIIL = c1086920eHX.LJIJJLI;
        C1082400eAF c1082400eAF = new C1082400eAF();
        if (abstractC1082920eB5 != null) {
            strLJ = abstractC1082920eB5.LJ();
        }
        c1082400eAF.LIZ = strLJ;
        c1082400eAF.LIZIZ = true;
        c1082400eAF.LIZJ = true;
        C1082390eAE params = c1082400eAF.LIZ();
        Intrinsics.checkNotNullParameter(params, "params");
        c1082440eAJ.LJII = params;
        c1082440eAJ.LJIIIIZZ = new InterfaceC1034380cun() { // from class: X.0e84
            @Override // X.InterfaceC1034380cun
            public final void LIZ(List<IMContact> list) {
            }

            @Override // X.InterfaceC1034380cun
            public final void LIZIZ(IMContact iMContact, boolean z) {
            }

            @Override // X.InterfaceC1034380cun
            public final void onCancelClick() {
                Dialog dialog = ((C1069070dok) qModel).e;
                if (dialog != null) {
                    dialog.dismiss();
                }
            }

            @Override // X.InterfaceC1034380cun
            public final void LIZLLL(boolean z) {
                if (z) {
                    this.LIZ.T("show");
                }
            }

            @Override // X.InterfaceC1034380cun
            public final void onScrollStateChanged(int i) {
                MutableLiveData<Boolean> mutableLiveData;
                C1081060e85 c1081060e85 = (C1081060e85) C1065070diI.LIZ((C1069070dok) qModel, C1081060e85.class, null);
                if (c1081060e85 != null && (mutableLiveData = c1081060e85.e) != null) {
                    mutableLiveData.postValue(Boolean.TRUE);
                }
            }

            @Override // X.InterfaceC1034380cun
            public final void LIZJ(IMShareContactType itemType, IMContact iMContact) {
                Intrinsics.checkNotNullParameter(itemType, "itemType");
                IImShareCallback iImShareCallback = ((SharePanelModel) qModel).LJIIJ().LJIIIZ;
                if (iImShareCallback != null) {
                    iImShareCallback.onPanelHeadClick(false, iMContact, itemType.getKey());
                }
            }

            @Override // X.InterfaceC1034380cun
            public final void LJFF(IMContact iMContact, String str) {
                C1081060e85 c1081060e85;
                C1081060e85 c1081060e852;
                if (iMContact != null && (c1081060e852 = (C1081060e85) C1065070diI.LIZ((C1069070dok) qModel, C1081060e85.class, null)) != null && !((ArrayList) c1081060e852.i).contains(iMContact)) {
                    ((ArrayList) c1081060e852.i).add(iMContact);
                }
                if (str != null && (c1081060e85 = (C1081060e85) C1065070diI.LIZ((C1069070dok) qModel, C1081060e85.class, null)) != null) {
                    c1081060e85.Yk1(str);
                }
            }

            @Override // X.InterfaceC1034380cun
            public final void LJ(IMShareContactType itemType, IMContact iMContact) {
                C1084170eD6 c1084170eD6;
                String string;
                Integer numValueOf;
                int iIntValue;
                C1084170eD6 c1084170eD62;
                int i;
                SharePackage sharePackageLIZIZ;
                Bundle extras;
                C1084170eD6 c1084170eD63;
                Intrinsics.checkNotNullParameter(itemType, "itemType");
                this.LIZ.T("click");
                if (iMContact != null) {
                    SharePanelModel sharePanelModel = (SharePanelModel) qModel;
                    IImShareCallback iImShareCallback = sharePanelModel.LJIIJ().LJIIIZ;
                    if (iImShareCallback != null) {
                        iImShareCallback.onPanelHeadClick(true, iMContact, itemType.getKey());
                    }
                    IImShareCallback iImShareCallback2 = sharePanelModel.LJIIJ().LJIIIZ;
                    if (iImShareCallback2 != null) {
                        iImShareCallback2.onContactSelect(iMContact);
                    }
                }
                if (IMShareContactType.RECENT == itemType) {
                    C1082430eAI c1082430eAI = this.LIZ;
                    AbstractC1082920eB5 abstractC1082920eB52 = abstractC1082920eB5;
                    if ((Intrinsics.areEqual(c1082430eAI.a.LJFF.getItemType(), "luna_page") || Intrinsics.areEqual(c1082430eAI.a.LJFF.getItemType(), "music_card")) && abstractC1082920eB52 != null && (c1084170eD63 = abstractC1082920eB52.LJI) != null) {
                        c1084170eD63.LIZ(new C1086610eH2(itemType.getKey()), true);
                        return;
                    }
                    return;
                }
                if (IMShareContactType.WECHAT == itemType) {
                    C1082430eAI c1082430eAI2 = this.LIZ;
                    AbstractC1082920eB5 abstractC1082920eB53 = abstractC1082920eB5;
                    c1082430eAI2.getClass();
                    if (abstractC1082920eB53 == null || (sharePackageLIZIZ = abstractC1082920eB53.LIZIZ()) == null || (extras = sharePackageLIZIZ.getExtras()) == null || (string = extras.getString("enter_from")) == null) {
                        string = "";
                    }
                    Integer numValueOf2 = null;
                    if (abstractC1082920eB53 != null) {
                        numValueOf = Integer.valueOf(abstractC1082920eB53.LJI());
                    } else {
                        numValueOf = null;
                    }
                    if (abstractC1082920eB53 instanceof C1082940eB7) {
                        C1082940eB7 c1082940eB7 = (C1082940eB7) abstractC1082920eB53;
                        if (c1082940eB7 != null) {
                            if (c1082940eB7.LJIIIIZZ().getAwemeType() == 68) {
                                i = 37;
                            } else {
                                i = 1;
                            }
                            numValueOf2 = Integer.valueOf(i);
                        }
                        numValueOf = numValueOf2;
                    }
                    HashMap map = new HashMap();
                    map.put("enter_from", string);
                    if (numValueOf != null) {
                        iIntValue = numValueOf.intValue();
                    } else {
                        iIntValue = -1;
                    }
                    map.put("schema_type", Integer.valueOf(iIntValue));
                    C1093370eRw.LIZIZ(map);
                    if ((Intrinsics.areEqual(c1082430eAI2.a.LJFF.getItemType(), "luna_page") || Intrinsics.areEqual(c1082430eAI2.a.LJFF.getItemType(), "music_card") || Intrinsics.areEqual(c1082430eAI2.a.LJFF.getItemType(), "music") || Intrinsics.areEqual(c1082430eAI2.a.LJFF.getItemType(), "sticker")) && abstractC1082920eB53 != null && (c1084170eD62 = abstractC1082920eB53.LJI) != null) {
                        c1084170eD62.LIZ(new C1086610eH2(itemType.getKey()), true);
                    }
                    Dialog dialog = ((C1069070dok) qModel).e;
                    if (dialog == null) {
                        return;
                    }
                    dialog.dismiss();
                    return;
                }
                if (C1081650e92.LIZ(itemType)) {
                    Dialog dialog2 = ((C1069070dok) qModel).e;
                    if (dialog2 == null) {
                        return;
                    }
                    dialog2.dismiss();
                    return;
                }
                if (IMShareContactType.CONTACT != itemType) {
                    return;
                }
                C1082430eAI c1082430eAI3 = this.LIZ;
                AbstractC1082920eB5 abstractC1082920eB54 = abstractC1082920eB5;
                c1082430eAI3.getClass();
                if (abstractC1082920eB54 == null || (c1084170eD6 = abstractC1082920eB54.LJI) == null) {
                    return;
                }
                c1084170eD6.LIZ(new C1086610eH2(itemType.getKey()), false);
            }
        };
        AbstractC1069060doj abstractC1069060doj3 = c1069070dok.l;
        if ((abstractC1069060doj3 instanceof C1082910eB4) && (c1082910eB4 = (C1082910eB4) abstractC1069060doj3) != null) {
            c1082440eAJ.LJIIIZ = c1082910eB4.LJIIIZ();
        }
        c1082440eAJ.LJIJ = C20647415k5.LIZIZ.LIZ();
        this.b = IMProxy.get().getShareService().LJFF(c1082440eAJ.LIZ());
    }
}
