package com.amap.api.maps2d;

import X.C1254720ieB;
import android.app.Activity;
import android.app.Fragment;
import android.os.Bundle;
import android.os.Parcel;
import android.os.RemoteException;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.amap.api.interfaces.IAMap;
import com.amap.api.interfaces.IMapFragmentDelegate;
import com.amap.api.mapcore2d.ar;
import com.amap.api.mapcore2d.cm;
import com.amap.api.maps2d.model.RuntimeRemoteException;
import com.bytedance.timon.scenecontext.SceneContextTracker;
import com.bytedance.timon.scenecontext.api.SceneInfoNode;
import com.bytedance.timon.scenecontext.api.SceneInfoType;
import com.ss.android.ugc.aweme.R;

/* loaded from: classes41.dex */
public class MapFragment extends Fragment {
    public AMap a;
    public IMapFragmentDelegate b;

    public View com_amap_api_maps2d_MapFragment_fork_by_sceneContext_onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        return com_amap_api_maps2d_MapFragment_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$FragmentLancet_onCreateView(this, layoutInflater, viewGroup, bundle);
    }

    @Override // android.app.Fragment
    public void onAttach(Activity activity) {
        boolean zPush = SceneContextTracker.push(this, "onAttach", "fragment");
        com_amap_api_maps2d_MapFragment_fork_by_sceneContext_onAttach(activity);
        SceneContextTracker.pop(zPush);
    }

    @Override // android.app.Fragment
    public void onCreate(Bundle bundle) {
        boolean zPush = SceneContextTracker.push(this, "onCreate", "fragment");
        com_amap_api_maps2d_MapFragment_fork_by_sceneContext_onCreate(bundle);
        SceneContextTracker.pop(zPush);
    }

    @Override // android.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        boolean zPush = SceneContextTracker.push(this, "onCreateView", "fragment");
        View viewCom_amap_api_maps2d_MapFragment_fork_by_sceneContext_onCreateView = com_amap_api_maps2d_MapFragment_fork_by_sceneContext_onCreateView(layoutInflater, viewGroup, bundle);
        SceneContextTracker.pop(zPush);
        return viewCom_amap_api_maps2d_MapFragment_fork_by_sceneContext_onCreateView;
    }

    @Override // android.app.Fragment
    public void onDestroy() {
        boolean zPush = SceneContextTracker.push(this, "onDestroy", "fragment");
        com_amap_api_maps2d_MapFragment_fork_by_sceneContext_onDestroy();
        SceneContextTracker.pop(zPush);
    }

    @Override // android.app.Fragment
    public void onDestroyView() {
        boolean zPush = SceneContextTracker.push(this, "onDestroyView", "fragment");
        com_amap_api_maps2d_MapFragment_fork_by_sceneContext_onDestroyView();
        SceneContextTracker.pop(zPush);
    }

    @Override // android.app.Fragment
    public void onPause() {
        boolean zPush = SceneContextTracker.push(this, "onPause", "fragment");
        com_amap_api_maps2d_MapFragment_fork_by_sceneContext_onPause();
        SceneContextTracker.pop(zPush);
    }

    @Override // android.app.Fragment
    public void onResume() {
        boolean zPush = SceneContextTracker.push(this, "onResume", "fragment");
        com_amap_api_maps2d_MapFragment_fork_by_sceneContext_onResume();
        SceneContextTracker.pop(zPush);
    }

    @Override // android.app.Fragment
    public void onSaveInstanceState(Bundle bundle) {
        boolean zPush = SceneContextTracker.push(this, "onSaveInstanceState", "fragment");
        com_amap_api_maps2d_MapFragment_fork_by_sceneContext_onSaveInstanceState(bundle);
        SceneContextTracker.pop(zPush);
    }

    public static MapFragment newInstance() {
        return newInstance(new AMapOptions());
    }

    public void com_amap_api_maps2d_MapFragment_fork_by_sceneContext_onDestroy() {
        try {
            getMapFragmentDelegate().onDestroy();
        } catch (RemoteException e) {
            cm.a(e, "MapFragment", "onDestroy");
        }
        super.onDestroy();
    }

    public void com_amap_api_maps2d_MapFragment_fork_by_sceneContext_onDestroyView() {
        try {
            getMapFragmentDelegate().onDestroyView();
        } catch (RemoteException e) {
            cm.a(e, "MapFragment", "onDestroyView");
        }
        super.onDestroyView();
    }

    public void com_amap_api_maps2d_MapFragment_fork_by_sceneContext_onPause() {
        super.onPause();
        try {
            getMapFragmentDelegate().onPause();
        } catch (RemoteException e) {
            cm.a(e, "MapFragment", "onPause");
        }
    }

    public void com_amap_api_maps2d_MapFragment_fork_by_sceneContext_onResume() {
        super.onResume();
        try {
            getMapFragmentDelegate().onResume();
        } catch (RemoteException e) {
            cm.a(e, "MapFragment", "onResume");
        }
    }

    public IMapFragmentDelegate getMapFragmentDelegate() {
        if (this.b == null) {
            this.b = new ar();
        }
        if (getActivity() != null) {
            this.b.setContext(getActivity());
        }
        return this.b;
    }

    @Override // android.app.Fragment, android.content.ComponentCallbacks
    public void onLowMemory() {
        super.onLowMemory();
        try {
            getMapFragmentDelegate().onLowMemory();
        } catch (RemoteException e) {
            cm.a(e, "MapFragment", "onLowMemory");
        }
    }

    public AMap getMap() {
        IMapFragmentDelegate mapFragmentDelegate = getMapFragmentDelegate();
        if (mapFragmentDelegate == null) {
            return null;
        }
        try {
            IAMap map = mapFragmentDelegate.getMap();
            if (map == null) {
                return null;
            }
            if (this.a == null) {
                this.a = new AMap(map);
            }
            return this.a;
        } catch (RemoteException e) {
            cm.a(e, "MapFragment", "getMap");
            throw new RuntimeRemoteException(e);
        }
    }

    public void com_amap_api_maps2d_MapFragment_fork_by_sceneContext_onAttach(Activity activity) {
        super.onAttach(activity);
    }

    @Override // android.app.Fragment
    public void setArguments(Bundle bundle) {
        super.setArguments(bundle);
    }

    public void com_amap_api_maps2d_MapFragment_fork_by_sceneContext_onCreate(Bundle bundle) {
        super.onCreate(bundle);
        try {
            getMapFragmentDelegate().onCreate(bundle);
        } catch (RemoteException e) {
            cm.a(e, "MapFragment", "onCreate");
        }
    }

    public void com_amap_api_maps2d_MapFragment_fork_by_sceneContext_onSaveInstanceState(Bundle bundle) {
        try {
            getMapFragmentDelegate().onSaveInstanceState(bundle);
        } catch (RemoteException e) {
            cm.a(e, "MapFragment", "onSaveInstanceState");
        }
        super.onSaveInstanceState(bundle);
    }

    public static MapFragment newInstance(AMapOptions aMapOptions) {
        MapFragment mapFragment = new MapFragment();
        Bundle bundle = new Bundle();
        try {
            Parcel parcelObtain = Parcel.obtain();
            aMapOptions.writeToParcel(parcelObtain, 0);
            bundle.putByteArray("MapOptions", parcelObtain.marshall());
        } catch (Throwable th) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
        }
        mapFragment.setArguments(bundle);
        return mapFragment;
    }

    public View com_amap_api_maps2d_MapFragment__onCreateView$___twin___(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        if (bundle == null) {
            try {
                bundle = getArguments();
            } catch (RemoteException e) {
                cm.a(e, "MapFragment", "onCreateView");
                return null;
            }
        }
        return getMapFragmentDelegate().onCreateView(layoutInflater, viewGroup, bundle);
    }

    @Override // android.app.Fragment
    public void onInflate(Activity activity, AttributeSet attributeSet, Bundle bundle) {
        super.onInflate(activity, attributeSet, bundle);
        try {
            getMapFragmentDelegate().onInflate(activity, new AMapOptions(), bundle);
        } catch (RemoteException e) {
            cm.a(e, "MapFragment", "onInflate");
        }
    }

    public static View com_amap_api_maps2d_MapFragment_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$FragmentLancet_onCreateView(MapFragment mapFragment, LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        View viewCom_amap_api_maps2d_MapFragment__onCreateView$___twin___ = mapFragment.com_amap_api_maps2d_MapFragment__onCreateView$___twin___(layoutInflater, viewGroup, bundle);
        if (viewCom_amap_api_maps2d_MapFragment__onCreateView$___twin___ != null && C1254720ieB.LIZIZ) {
            SceneInfoNode sceneInfoNode = new SceneInfoNode(mapFragment.getClass().getName(), "", SceneInfoType.fragment);
            Bundle arguments = mapFragment.getArguments();
            if (arguments != null && (arguments.getSerializable("timon_producer_action") instanceof SceneInfoNode)) {
                sceneInfoNode.setProducer((SceneInfoNode) arguments.getSerializable("timon_producer_action"));
            }
            viewCom_amap_api_maps2d_MapFragment__onCreateView$___twin___.setTag(R.id._0j__res_0x7f0aad05, sceneInfoNode);
        }
        return viewCom_amap_api_maps2d_MapFragment__onCreateView$___twin___;
    }
}
