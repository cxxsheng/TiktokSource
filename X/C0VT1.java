package X;

import Y.ACListenerS546S0100000_19;
import Y.ACallableS219S0000000_19;
import android.content.Context;
import android.content.DialogInterface;
import android.content.pm.PackageInfo;
import android.os.Message;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.collection.WeakHandler;
import com.bytedance.ies.NullValueException;
import com.bytedance.ies.dmt.ui.dialog.DmtDialog;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.services.apm.api.EnsureManager;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.compliance.api.ComplianceServiceProvider;
import com.ss.android.ugc.aweme.global.config.settings.pojo.VCDV1ConfigStruct;
import com.ss.android.ugc.aweme.profile.model.User;

/* renamed from: X.0VT1, reason: invalid class name */
/* loaded from: classes13.dex */
public final class C0VT1 extends AbstractC802420VSz implements WeakHandler.IHandler {
    public final C808190VgM d;
    public final WeakHandler e;
    public final C0VT2 f;

    /* JADX WARN: Type inference failed for: r0v2, types: [X.0VT2] */
    public C0VT1(Context context) {
        super(context);
        this.d = new C808190VgM(context);
        WeakHandler weakHandler = new WeakHandler(this);
        QmiHandler.setName2(weakHandler, "AwemeHotsoonSync_<init>_mHandler");
        this.e = weakHandler;
        this.f = new InterfaceC808220VgP<C808200VgN>() { // from class: X.0VT2
            @Override // X.InterfaceC808220VgP
            public final void MQ(InterfaceC808300VgX interfaceC808300VgX) {
                AbstractC808170VgK abstractC808170VgK = (AbstractC808170VgK) interfaceC808300VgX;
                C0VT1 c0vt1 = this.a;
                if (c0vt1.b != null) {
                    if (abstractC808170VgK.LJ == 0) {
                        c0vt1.LIZJ();
                        C800460VLl.LIZ().queryUser(c0vt1.e, "AwemeHotsoonSync_updateUser");
                    } else {
                        InterfaceC802200VSd interfaceC802200VSd = c0vt1.c;
                        if (interfaceC802200VSd == null) {
                            return;
                        }
                        interfaceC802200VSd.onFailure(new C802210VSe(false, null));
                    }
                }
            }
        };
    }

    @Override // X.AbstractC802420VSz
    public final void LIZLLL(InterfaceC802200VSd interfaceC802200VSd) {
        super.LIZLLL(null);
        C1008460cEz.LIZIZ().LIZ(this.e, new ACallableS219S0000000_19(11), 2);
    }

    public final String LJ(int i) {
        String nickname = "";
        if (this.b == null) {
            return "";
        }
        C0VQW[] c0vqwArr = {C0VQW.LJFF, C0VQW.LJI, C0VQW.LJ, C0VQW.LIZLLL, C0VQW.LJII};
        int[] iArr = {R.string.__res_0x7f1106d1, R.string.__res_0x7f110706, R.string.__res_0x7f1106d6, R.string.__res_0x7f110704, R.string.__res_0x7f1106fd};
        String string = "";
        int i2 = 0;
        while (true) {
            if (i2 >= 5) {
                break;
            }
            if (C0VQV.LIZLLL.LIZ(c0vqwArr[i2].LIZ)) {
                string = this.b.getString(iArr[i2]);
                User userLIZJ = C800460VLl.LIZJ();
                if (i2 == 0) {
                    if (userLIZJ != null) {
                        String bindPhone = userLIZJ.getBindPhone();
                        try {
                            if (!TextUtils.isEmpty(bindPhone)) {
                                StringBuilder sb = StringBuilderCache.get();
                                sb.append(bindPhone.substring(0, 3));
                                sb.append("*****");
                                sb.append(bindPhone.substring(bindPhone.length() - 3, bindPhone.length()));
                                nickname = StringBuilderCache.release(sb);
                                break;
                            }
                            continue;
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ac.n.ies1.im.awe16", "gculogte", "java/lang/Exception", ProfileManager.VERSION);
                            EnsureManager.ensureNotReachHere(e, "aweme-account-throwable");
                        }
                    } else {
                        continue;
                    }
                } else if (userLIZJ != null) {
                    nickname = userLIZJ.getNickname();
                    break;
                }
            }
            i2++;
        }
        return this.b.getString(i, string, nickname);
    }

    @Override // X.AbstractC802420VSz
    public final void LIZ(InterfaceC802200VSd interfaceC802200VSd) {
        PackageInfo packageInfoCom_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo;
        int i;
        int iIntValue;
        VCDV1ConfigStruct vCDV1ConfigStructLIZ;
        Integer appVersion;
        super.LIZ(interfaceC802200VSd);
        if (C800460VLl.LIZJ().isSecret()) {
            String string = this.b.getString(R.string.__res_0x7f113a48);
            DmtDialog.Builder builder = new DmtDialog.Builder(this.b);
            builder.setTitle(string);
            builder.setPositiveButton(R.string.__res_0x7f110ec2, (DialogInterface.OnClickListener) null);
            builder.create().showDmtDialog();
            return;
        }
        if (ComplianceServiceProvider.teenModeService().isTeenModeON()) {
            String string2 = this.b.getString(R.string.__res_0x7f113a47);
            DmtDialog.Builder builder2 = new DmtDialog.Builder(this.b);
            builder2.setTitle(string2);
            builder2.setPositiveButton(R.string.__res_0x7f110ec2, (DialogInterface.OnClickListener) null);
            builder2.create().showDmtDialog();
            return;
        }
        if (!this.d.LIZIZ("HOTSOON")) {
            if (this.b != null) {
                VCDV1ConfigStruct vCDV1ConfigStructLIZ2 = C400101aG.LIZ();
                String string3 = this.b.getString(R.string.__res_0x7f113990);
                LJ(R.string.__res_0x7f11398d);
                if (vCDV1ConfigStructLIZ2 != null) {
                    try {
                        string3 = vCDV1ConfigStructLIZ2.getTitleNotInstall();
                        vCDV1ConfigStructLIZ2.getTextNotInstall();
                    } catch (NullValueException | NullPointerException e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ac.n.ies1.im.awe16", "snot1ins3di", "com/bytedance/ies/NullValueException", ProfileManager.VERSION);
                        EnsureManager.ensureNotReachHere(e, "aweme-account-throwable");
                    }
                }
                DmtDialog.Builder builder3 = new DmtDialog.Builder(this.b);
                builder3.setTitle(string3);
                builder3.setMessage(this.b.getString(R.string.__res_0x7f11398f));
                builder3.setPositiveButton(R.string.__res_0x7f111e60, (DialogInterface.OnClickListener) null);
                builder3.create().showDmtDialog();
                return;
            }
            return;
        }
        Context context = this.b;
        synchronized (C0VT6.class) {
            try {
                packageInfoCom_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo(context.getPackageManager(), "com.ss.android.ugc.live", 1);
            } catch (Exception e2) {
                CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.ut.sys24", "gapppaci", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
                packageInfoCom_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo = null;
            }
        }
        if (packageInfoCom_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo != null) {
            i = packageInfoCom_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo.versionCode;
        } else {
            i = -1;
        }
        try {
            vCDV1ConfigStructLIZ = C400101aG.LIZ();
        } catch (NullValueException e3) {
            CatcherTrace.reportThrowable(e3, "c.s.a.u.aw.ac.bu.vc.vcd1", "gminsup1appve", "com/bytedance/ies/NullValueException", ProfileManager.VERSION);
            EnsureManager.ensureNotReachHere(e3, "aweme-account-throwable");
        }
        if (vCDV1ConfigStructLIZ != null && (appVersion = vCDV1ConfigStructLIZ.getAppVersion()) != null) {
            iIntValue = appVersion.intValue();
        } else {
            iIntValue = 0;
        }
        if (i < iIntValue) {
            if (this.b != null) {
                VCDV1ConfigStruct vCDV1ConfigStructLIZ3 = C400101aG.LIZ();
                String string4 = this.b.getString(R.string.__res_0x7f113993);
                String strLJ = LJ(R.string.__res_0x7f113992);
                if (vCDV1ConfigStructLIZ3 != null) {
                    try {
                        string4 = vCDV1ConfigStructLIZ3.getTitleLowVersion();
                        strLJ = vCDV1ConfigStructLIZ3.getTextLowVersion();
                    } catch (NullValueException | NullPointerException e4) {
                        CatcherTrace.reportThrowable(e4, "c.s.a.u.aw.ac.n.ies1.im.awe16", "sveerdi", "com/bytedance/ies/NullValueException", ProfileManager.VERSION);
                        EnsureManager.ensureNotReachHere(e4, "aweme-account-throwable");
                    }
                }
                DmtDialog.Builder builder4 = new DmtDialog.Builder(this.b);
                builder4.setTitle(string4);
                builder4.setMessage(strLJ);
                builder4.setPositiveButton(R.string.__res_0x7f111e60, (DialogInterface.OnClickListener) null);
                builder4.create().showDmtDialog();
                return;
            }
            return;
        }
        VCDV1ConfigStruct vCDV1ConfigStructLIZ4 = C400101aG.LIZ();
        String string5 = this.b.getString(R.string.__res_0x7f112488);
        String string6 = this.b.getString(R.string.__res_0x7f11398b);
        if (vCDV1ConfigStructLIZ4 != null) {
            try {
                string5 = vCDV1ConfigStructLIZ4.getTitleOpenAuth();
                string6 = vCDV1ConfigStructLIZ4.getTextOpenAuth();
            } catch (NullValueException | NullPointerException e5) {
                CatcherTrace.reportThrowable(e5, "c.s.a.u.aw.ac.n.ies1.im.awe16", "susaidi", "com/bytedance/ies/NullValueException", ProfileManager.VERSION);
                EnsureManager.ensureNotReachHere(e5, "aweme-account-throwable");
            }
        }
        DmtDialog.Builder builder5 = new DmtDialog.Builder(this.b);
        builder5.setTitle(string5);
        builder5.setMessage(string6);
        builder5.setPositiveButton(R.string.__res_0x7f1150da, new ACListenerS546S0100000_19(this, 47));
        builder5.setNegativeButton(R.string.__res_0x7f11398c, (DialogInterface.OnClickListener) null);
        builder5.create().showDmtDialog();
    }

    @Override // com.bytedance.common.utility.collection.WeakHandler.IHandler
    public final void handleMsg(Message message) {
        String str;
        String updateUserFrom;
        if (this.b == null) {
            return;
        }
        int i = message.what;
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    if (i == 112) {
                        Object obj = message.obj;
                        if (obj instanceof Exception) {
                            LIZIZ();
                            InterfaceC802200VSd interfaceC802200VSd = this.c;
                            if (interfaceC802200VSd != null) {
                                interfaceC802200VSd.onSuccess(new C802210VSe(true, null));
                                return;
                            }
                            return;
                        }
                        User user = (User) obj;
                        if (user != null) {
                            updateUserFrom = user.getUpdateUserFrom();
                        } else {
                            updateUserFrom = "unknown";
                        }
                        C800460VLl.LIZ().updateCurUser(user, updateUserFrom);
                        LIZIZ();
                        if (user != null) {
                            InterfaceC802200VSd interfaceC802200VSd2 = this.c;
                            if (interfaceC802200VSd2 == null) {
                                return;
                            }
                            interfaceC802200VSd2.onSuccess(new C802210VSe(true, null));
                            return;
                        }
                        InterfaceC802200VSd interfaceC802200VSd3 = this.c;
                        if (interfaceC802200VSd3 == null) {
                            return;
                        }
                        interfaceC802200VSd3.onFailure(new C802210VSe(false, "Failed to update User data"));
                        return;
                    }
                    return;
                }
                Object obj2 = message.obj;
                LIZIZ();
                if (obj2 instanceof Exception) {
                    InterfaceC802200VSd interfaceC802200VSd4 = this.c;
                    if (interfaceC802200VSd4 == null) {
                        return;
                    }
                    interfaceC802200VSd4.onFailure(new C802210VSe(false, obj2.toString()));
                    return;
                }
                LIZJ();
                C800460VLl.LIZ().queryUser(this.e, "AwemeHotsoonSync_updateUser");
                return;
            }
            LIZIZ();
            return;
        }
        Object obj3 = message.obj;
        if (obj3 instanceof Exception) {
            InterfaceC802200VSd interfaceC802200VSd5 = this.c;
            if (interfaceC802200VSd5 != null) {
                interfaceC802200VSd5.onFailure(new C802210VSe(false, obj3.toString()));
            }
            LIZIZ();
            return;
        }
        C0VT3 c0vt3 = (C0VT3) obj3;
        String str2 = "";
        if (c0vt3 != null && c0vt3.LIZ() != null && !TextUtils.isEmpty(c0vt3.LIZ().LIZ())) {
            User userLIZJ = C800460VLl.LIZJ();
            if (userLIZJ == null) {
                str = "";
            } else {
                String nickname = userLIZJ.getNickname();
                UrlModel avatarThumb = userLIZJ.getAvatarThumb();
                if (avatarThumb != null && avatarThumb.getUrlList() != null && avatarThumb.getUrlList().size() > 0) {
                    str2 = avatarThumb.getUrlList().get(0);
                }
                str = str2;
                str2 = nickname;
            }
            this.d.LIZ(new C808140VgH(c0vt3.LIZ().LIZ(), str2, str), this.f);
        } else {
            InterfaceC802200VSd interfaceC802200VSd6 = this.c;
            if (interfaceC802200VSd6 != null) {
                interfaceC802200VSd6.onFailure(new C802210VSe(false, ""));
            }
        }
        LIZIZ();
    }
}
