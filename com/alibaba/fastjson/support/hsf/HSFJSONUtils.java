package com.alibaba.fastjson.support.hsf;

import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.fastjson.parser.DefaultJSONParser;
import com.alibaba.fastjson.parser.JSONLexerBase;
import com.alibaba.fastjson.parser.ParseContext;
import com.alibaba.fastjson.parser.SymbolTable;
import com.alibaba.fastjson.util.TypeUtils;
import java.lang.reflect.Method;
import java.lang.reflect.Type;

/* loaded from: classes49.dex */
public class HSFJSONUtils {
    public static final SymbolTable typeSymbolTable = new SymbolTable(1024);
    public static final char[] fieldName_argsTypes = "\"argsTypes\"".toCharArray();
    public static final char[] fieldName_argsObjs = "\"argsObjs\"".toCharArray();
    public static final char[] fieldName_type = "\"@type\":".toCharArray();

    public static Object[] parseInvocationArguments(String str, MethodLocator methodLocator) {
        DefaultJSONParser defaultJSONParser = new DefaultJSONParser(str);
        JSONLexerBase jSONLexerBase = (JSONLexerBase) defaultJSONParser.getLexer();
        Object[] objArr = null;
        ParseContext context = defaultJSONParser.setContext(null, null);
        int i = jSONLexerBase.token();
        int i2 = 0;
        if (i == 12) {
            char[] cArr = fieldName_argsTypes;
            SymbolTable symbolTable = typeSymbolTable;
            String[] strArrScanFieldStringArray = jSONLexerBase.scanFieldStringArray(cArr, -1, symbolTable);
            if (strArrScanFieldStringArray == null && jSONLexerBase.matchStat == -2 && "com.alibaba.fastjson.JSONObject".equals(jSONLexerBase.scanFieldString(fieldName_type))) {
                strArrScanFieldStringArray = jSONLexerBase.scanFieldStringArray(cArr, -1, symbolTable);
            }
            Method methodFindMethod = methodLocator.findMethod(strArrScanFieldStringArray);
            if (methodFindMethod == null) {
                jSONLexerBase.close();
                JSONObject object = JSON.parseObject(str);
                Method methodFindMethod2 = methodLocator.findMethod((String[]) object.getObject("argsTypes", String[].class));
                JSONArray jSONArray = object.getJSONArray("argsObjs");
                if (jSONArray == null) {
                    return null;
                }
                Type[] genericParameterTypes = methodFindMethod2.getGenericParameterTypes();
                Object[] objArr2 = new Object[genericParameterTypes.length];
                while (i2 < genericParameterTypes.length) {
                    objArr2[i2] = jSONArray.getObject(i2, genericParameterTypes[i2]);
                    i2++;
                }
                return objArr2;
            }
            Type[] genericParameterTypes2 = methodFindMethod.getGenericParameterTypes();
            jSONLexerBase.skipWhitespace();
            if (jSONLexerBase.getCurrent() == ',') {
                jSONLexerBase.next();
            }
            if (jSONLexerBase.matchField2(fieldName_argsObjs)) {
                jSONLexerBase.nextToken();
                ParseContext context2 = defaultJSONParser.setContext(context, null, "argsObjs");
                Object[] array = defaultJSONParser.parseArray(genericParameterTypes2);
                context2.object = array;
                defaultJSONParser.accept(13);
                defaultJSONParser.handleResovleTask(null);
                objArr = array;
            }
            defaultJSONParser.close();
            return objArr;
        }
        if (i != 14) {
            return null;
        }
        String[] strArrScanFieldStringArray2 = jSONLexerBase.scanFieldStringArray(null, -1, typeSymbolTable);
        jSONLexerBase.skipWhitespace();
        char current = jSONLexerBase.getCurrent();
        if (current == ']') {
            Type[] genericParameterTypes3 = methodLocator.findMethod(null).getGenericParameterTypes();
            Object[] objArr3 = new Object[strArrScanFieldStringArray2.length];
            while (i2 < strArrScanFieldStringArray2.length) {
                Type type = genericParameterTypes3[i2];
                String str2 = strArrScanFieldStringArray2[i2];
                if (type != String.class) {
                    objArr3[i2] = TypeUtils.cast(str2, type, defaultJSONParser.getConfig());
                } else {
                    objArr3[i2] = str2;
                }
                i2++;
            }
            return objArr3;
        }
        if (current == ',') {
            jSONLexerBase.next();
            jSONLexerBase.skipWhitespace();
        }
        jSONLexerBase.nextToken(14);
        Object[] array2 = defaultJSONParser.parseArray(methodLocator.findMethod(strArrScanFieldStringArray2).getGenericParameterTypes());
        jSONLexerBase.close();
        return array2;
    }
}
