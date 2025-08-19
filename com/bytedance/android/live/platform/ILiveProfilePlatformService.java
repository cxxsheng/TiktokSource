package com.bytedance.android.live.platform;

import X.C946090acO;
import X.C946100acP;
import X.C953530aoO;
import X.InterfaceC953360ao7;
import X.InterfaceC953500aoL;
import X.InterfaceC953800aop;
import X.InterfaceC954200apT;
import X.InterfaceC955170ar2;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import com.bytedance.android.live.base.IService;
import com.bytedance.android.live.profile.NewProfileInfoViewModel;
import com.bytedance.android.live.profile.ui.component.base.DataAssembler;
import java.util.List;

/* loaded from: classes16.dex */
public interface ILiveProfilePlatformService extends IService {
    <T extends C946100acP> InterfaceC953500aoL<T> createAssembledDataHandler(InterfaceC953360ao7 interfaceC953360ao7);

    DataAssembler<C946090acO> createButtonAreaComponent(InterfaceC953360ao7 interfaceC953360ao7, ViewGroup viewGroup);

    NewProfileInfoViewModel createProfileViewModel(Fragment fragment);

    InterfaceC954200apT createTagItem(InterfaceC953360ao7 interfaceC953360ao7, long j);

    C953530aoO getProfileBtnResource();

    List<InterfaceC953800aop> processBusinessOpenAreaDescList(List<? extends InterfaceC953800aop> list);

    List<InterfaceC955170ar2> processCompDescList(List<InterfaceC955170ar2> list);
}
